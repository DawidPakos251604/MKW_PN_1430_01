package pl.library;

import pl.library.kafka.KafkaConsumerService;

public class ConsumerServiceMain {
    public static void main(String[] args) throws Exception {
        String topic = "wypozyczenia";
        //linijka odkomentowywana tylko raz po uruchomieniu dockera
        //KafkaConsumerService.createTopic(topic);

        new Thread(() ->
                KafkaConsumerService.consume(topic)
        ).start();

        new Thread(() ->
                KafkaConsumerService.consume(topic)
        ).start();
    }
}