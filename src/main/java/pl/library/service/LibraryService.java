package pl.library.service;

import com.mongodb.MongoCommandException;
import com.mongodb.client.*;
import org.bson.types.ObjectId;
import pl.library.entity.*;
import pl.library.kafka.KafkaProducerService;
import pl.library.repository.*;

public class LibraryService {

    private final BookRepository bookRepository;
    private final BorrowerRepository borrowerRepository;
    private final KafkaProducerService producer;

    public LibraryService(BookRepository bookRepository,
                          BorrowerRepository borrowerRepository, KafkaProducerService producer) {
        this.bookRepository = bookRepository;
        this.borrowerRepository = borrowerRepository;
        this.producer = producer;
    }

    public void borrowBook(ObjectId borrowerId, ObjectId bookId, String libraryName) {
        Borrower borrower = borrowerRepository.findById(borrowerId);
        Book book = bookRepository.findById(bookId);

        if (book == null) {
            throw new IllegalArgumentException("Nie znaleziono książki");
        }

        if (borrower == null) {
            throw new IllegalArgumentException("Nie znaleziono czytelnika");
        }


        // Sprawdzenie dostępności książki
        if (book.isAvailable() == 1) {
            throw new IllegalStateException("Książka jest już wypożyczona przez kogoś innego");
        }

        // Sprawdzenie czy użytkownik nie prekroczy limitu wypożyczanych książek
        if (borrower.getCurrentLoans().size() >= borrower.getMaxBorrows()) {
            throw new IllegalStateException("Przekroczono limit wypożyczeń");
        }

        MongoClient mongoClient = bookRepository.getMongoClient();
        try(ClientSession clientSession = mongoClient.startSession()) {
            clientSession.startTransaction();
            borrowerRepository.addBorrowedBook(borrowerId, bookId);
            bookRepository.increaseAvailable(bookId);
            clientSession.commitTransaction();
        } catch (MongoCommandException e) {
            throw new IllegalStateException("Nie udało się wypożyczyć książki");
        }

        Loan loan = new Loan(bookId, borrowerId, libraryName);

        producer.sendEvent(loan);
    }

    public void returnBook(ObjectId borrowerId, ObjectId bookId) {
        Borrower borrower = borrowerRepository.findById(borrowerId);
        Book book = bookRepository.findById(bookId);

        if (borrower == null) {
            throw new IllegalArgumentException("Nie znaleziono czytelnika");
        }

        if (book == null) {
            throw new IllegalArgumentException("Nie znaleziono książki");
        }

        // Sprawdzenie dostępności książki
        if (book.isAvailable() == 0) {
            throw new IllegalStateException("Książka nie jest wypożyczona");
        }

        // Sprawdzenie czy czytelnik ma książkę w swoich wypożyczeniach
        if (!borrower.getCurrentLoans().contains(bookId)) {
            throw new IllegalStateException("Książka nie jest wypożyczona przez tego czytelnika");
        }

        MongoClient mongoClient = bookRepository.getMongoClient();
        try(ClientSession clientSession = mongoClient.startSession()) {
            clientSession.startTransaction();
            borrowerRepository.removeBorrowedBook(borrowerId, bookId);
            bookRepository.decreaseAvailable(bookId);
            clientSession.commitTransaction();
        } catch (MongoCommandException e) {
            throw new IllegalStateException("Transakcja nie powiodła się");
        }
    }
}
