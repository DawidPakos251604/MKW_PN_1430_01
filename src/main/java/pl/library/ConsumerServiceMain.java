package pl.library;

import pl.library.entity.*;
import pl.library.kafka.KafkaConsumerService;

public class ConsumerServiceMain {
    public static void main(String[] args) throws Exception {
        String topic = "purchase-topic-created";
        KafkaConsumerService.createTopic(topic);

        Runnable consumerTask = () -> {
            try {
                KafkaConsumerService.consumeByGroup(topic);
            } catch (Exception e) {
                e.printStackTrace();
            }
        };

        Thread t1 = new Thread(consumerTask);
        Thread t2 = new Thread(consumerTask);
        t1.start();
        t2.start();
    }
}