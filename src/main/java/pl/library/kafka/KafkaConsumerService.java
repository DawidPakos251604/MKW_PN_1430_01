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
            "kafka1:9192,kafka2:9292,kafka3:9392";
    private static final String GROUP_ID = "borrower-group";
    private static String topicName;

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

    // ---- INIT GRUPY ----
    public static void initConsumerGroup() {
        Properties config = new Properties();
        config.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, BOOTSTRAP);
        config.put(ConsumerConfig.GROUP_ID_CONFIG, GROUP_ID);
        config.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG,
                StringDeserializer.class.getName());
        config.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG,
                StringDeserializer.class.getName());
        config.put(ConsumerConfig.ENABLE_AUTO_COMMIT_CONFIG, false);
        config.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest");

        for (int i = 0; i < 2; i++) {
            KafkaConsumer<String, String> consumer =
                    new KafkaConsumer<>(config);
            consumer.subscribe(List.of(topicName));
            consumerGroup.add(consumer);
        }
    }

    private static void consume(KafkaConsumer<String, String> consumer) {
        MongoClient mongoClient = MongoClients.create("mongodb://localhost:27017");
        MongoCollection<Document> collection =
                mongoClient.getDatabase("analytics")
                        .getCollection("borrow_events");

        consumer.poll(0);
        System.out.println("Assigned partitions: " + consumer.assignment());

        Duration timeout = Duration.of(100, ChronoUnit.MILLIS);

        while (true) {
            ConsumerRecords<String, String> records =
                    consumer.poll(timeout);

            for (ConsumerRecord<String, String> record : records) {
                try {
                    Loan event =
                            mapper.readValue(record.value(), Loan.class);
                    collection.insertOne(Document.parse(record.value()));
                    System.out.println("Saved event: " + event.getLoanId());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            if (!records.isEmpty()) {
                consumer.commitSync(); // EXACTLY ONCE
            }
        }
    }

    public static void consumeByGroup(String topic) throws Exception {
        topicName = topic;
        initConsumerGroup();

        ExecutorService executor = Executors.newFixedThreadPool(2);
        for (KafkaConsumer<String, String> consumer : consumerGroup) {
            executor.execute(() -> consume(consumer));
        }
    }
}
