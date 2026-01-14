package pl.library;

import pl.library.entity.*;
import pl.library.kafka.KafkaProducerService;

public class ProducerServiceMain {
    public static void main(String[] args) {
        KafkaProducerService kafkaProducerService = new KafkaProducerService("purchase-topic-created");
        Book book = new Book("Pan Tadeusz", 0);
        BorrowerType student = new Student();
        Borrower borrower = new Borrower("Anna", "Kowalska", student);
        Loan loan = new Loan(book.getId(), borrower.getId(), "Biblioteka" );
        kafkaProducerService.sendEvent(loan);
    }
}
