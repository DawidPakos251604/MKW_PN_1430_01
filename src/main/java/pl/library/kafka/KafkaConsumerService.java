package pl.library.kafka;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.mongodb.client.*;
import org.apache.kafka.clients.admin.*;
import org.apache.kafka.clients.consumer.*;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.bson.Document;
import pl.library.entity.Loan;

import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.concurrent.*;

public class KafkaConsumerService {

    private static final List<KafkaConsumer<String, String>> consumerGroup = new ArrayList<>();
    private static final String BOOTSTRAP =
            "localhost:9092,localhost:9094,localhost:9096";
    private static final String GROUP_ID = "borrower-group";
    private static final ObjectMapper mapper = new ObjectMapper();

    static {
        mapper.registerModule(new JavaTimeModule());
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    }

    // ---- TWORZENIE TEMATU ----
    public static void createTopic(String topic) throws Exception {
        Properties props = new Properties();
        props.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, BOOTSTRAP);

        try (Admin admin = Admin.create(props)) {
            NewTopic newTopic = new NewTopic(topic, 3, (short) 3);
            admin.createTopics(List.of(newTopic)).all().get();
            System.out.println("Topic created: " + topic);
        }
    }

    public static void consume(String topic) {
        Properties config = new Properties();
        config.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, BOOTSTRAP);
        config.put(ConsumerConfig.GROUP_ID_CONFIG, GROUP_ID);
        config.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG,
                StringDeserializer.class.getName());
        config.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG,
                StringDeserializer.class.getName());
        config.put(ConsumerConfig.ENABLE_AUTO_COMMIT_CONFIG, false);
        config.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest");

        KafkaConsumer<String, String> consumer =
                new KafkaConsumer<>(config);

        consumer.subscribe(List.of(topic));

        MongoClient mongoClient =
                MongoClients.create(
                        "mongodb://admin:adminpassword@localhost:27017/loanbook?authSource=admin"
                );

        MongoCollection<Document> collection =
                mongoClient.getDatabase("loanbook")
                        .getCollection("borrow_events");

        while (consumer.assignment().isEmpty()) {
            consumer.poll(Duration.ofMillis(100));
        }
        System.out.println(
                "Consumer " + Thread.currentThread().getName()
                + " | Assigned partitions: " + consumer.assignment()
        );

        while (true) {
            ConsumerRecords<String, String> records =
                    consumer.poll(Duration.ofMillis(500));

            for (ConsumerRecord<String, String> record : records) {
                collection.insertOne(Document.parse(record.value()));
                System.out.println(
                        "Consumed from partition "
                                + record.partition()
                );
            }

            if (!records.isEmpty()) {
                consumer.commitSync();
            }
        }
    }

}
