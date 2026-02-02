package pl.library;

import pl.library.entity.*;
import pl.library.kafka.KafkaProducerService;
import pl.library.repository.BookRepository;
import pl.library.repository.BookRepositoryImpl;
import pl.library.repository.BorrowerRepository;
import pl.library.repository.BorrowerRepositoryImpl;
import pl.library.service.LibraryService;

public class ProducerServiceMain {
    public static void main(String[] args) {
//        KafkaProducerService kafkaProducerService = new KafkaProducerService("wypozyczenia");
//        Book book = new Book("Pan Tadeusz", 0);
//        BorrowerType student = new Student();
//        Borrower borrower = new Borrower("Anna", "Kowalska", student);
//        Loan loan = new Loan(book.getId(), borrower.getId(), "Biblioteka" );
//
//        kafkaProducerService.sendEvent(loan);

        BookRepository bookRepo = new BookRepositoryImpl();
        BorrowerRepository borrowerRepo = new BorrowerRepositoryImpl();
        KafkaProducerService producer =
                new KafkaProducerService("wypozyczenia");

        Book book = new Book("Pan Tadeusz", 0);
        BorrowerType student = new Student();
        Borrower borrower = new Borrower("Anna", "Kowalska", student);

        bookRepo.add(book);
        borrowerRepo.add(borrower);

        LibraryService libraryService =
                new LibraryService(bookRepo, borrowerRepo, producer);

        libraryService.borrowBook(
                borrower.getId(),
                book.getId(),
                "Biblioteka"
        );
    }
}
