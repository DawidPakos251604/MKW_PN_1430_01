package pl.library.service;


import com.mongodb.client.MongoCollection;
import org.bson.Document;
import org.junit.jupiter.api.*;
import pl.library.entity.*;
import pl.library.repository.*;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class LibraryServiceTest {

    private BookRepositoryImpl bookRepository;
    private MongoCollection<Book> collectionBook;
    private List<Book> backupDataBook;
    private BorrowerRepositoryImpl borrowerRepository;
    private MongoCollection<Borrower> collectionBorrower;
    private List<Borrower> backupDataBorrower;

    @BeforeAll
    void setUp() {
        //Zrobenie kopi danych przed testami, aby operować w testach na pustej bazie
        bookRepository = new BookRepositoryImpl();
        collectionBook = bookRepository.getMongoCollection();
        backupDataBook = collectionBook.find().into(new ArrayList<>());
        collectionBook.deleteMany(new Document());

        borrowerRepository = new BorrowerRepositoryImpl();
        collectionBorrower = borrowerRepository.getMongoCollection();
        backupDataBorrower = collectionBorrower.find().into(new ArrayList<>());
        collectionBorrower.deleteMany(new Document());
    }

    @AfterAll
    void tearDown() {
        //Przywrócenie po testach pierwotnego stanu bazy danych
        collectionBook.deleteMany(new Document());
        if (!backupDataBook.isEmpty()) {
            collectionBook.insertMany(backupDataBook);
        }
        bookRepository.close();

        collectionBorrower.deleteMany(new Document());
        if (!backupDataBook.isEmpty()) {
            collectionBorrower.insertMany(backupDataBorrower);
        }
        bookRepository.close();
    }

//
//    private void injectEntityManager(Object repo, EntityManager em) {
//        try {
//            var field = repo.getClass().getDeclaredField("em");
//            field.setAccessible(true);
//            field.set(repo, em);
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    @Test
//    void testBorrowBookSuccess() {
//        service.borrowBook(student.getId(), book.getId());
//        BookMgd persisted = bookRepo.find(book.getId());
//        assertFalse(persisted.isAvailable());
//    }
//
//    @Test
//    void testReturnBookMakesItAvailable() {
//        service.borrowBook(student.getId(), book.getId());
//        service.returnBook(book.getId());
//        BookMgd persisted = bookRepo.find(book.getId());
//        assertTrue(persisted.isAvailable());
//    }
//
//    @Test
//    void testBorrowBookTwiceThrowsException() {
//        service.borrowBook(student.getId(), book.getId());
//        Exception ex = assertThrows(IllegalStateException.class, () ->
//                service.borrowBook(professor.getId(), book.getId()));
//        assertTrue(ex.getMessage().contains("wypożyczona"));
//    }
//
//    @Test
//    void testStudentCannotExceedMaxBorrows() {
//        BookMgd b1 = new BookMgd("Book 1");
//        BookMgd b2 = new BookMgd("Book 2");
//        BookMgd b3 = new BookMgd("Book 3");
//        BookMgd b4 = new BookMgd("Book 4");
//        em.persist(b1); em.persist(b2); em.persist(b3); em.persist(b4);
//
//        service.borrowBook(student.getId(), b1.getId());
//        service.borrowBook(student.getId(), b2.getId());
//        service.borrowBook(student.getId(), b3.getId());
//
//        Exception ex = assertThrows(IllegalStateException.class, () ->
//                service.borrowBook(student.getId(), b4.getId()));
//        assertTrue(ex.getMessage().contains("Przekroczono limit"));
//    }
//
//    @Test
//    void testProfessorCannotExceedMaxBorrows() {
//        BookMgd b1 = new BookMgd("Book 1");
//        BookMgd b2 = new BookMgd("Book 2");
//        BookMgd b3 = new BookMgd("Book 3");
//        BookMgd b4 = new BookMgd("Book 4");
//        BookMgd b5 = new BookMgd("Book 5");
//        BookMgd b6 = new BookMgd("Book 6");
//        em.persist(b1); em.persist(b2); em.persist(b3);
//        em.persist(b4); em.persist(b5); em.persist(b6);
//
//        service.borrowBook(professor.getId(), b1.getId());
//        service.borrowBook(professor.getId(), b2.getId());
//        service.borrowBook(professor.getId(), b3.getId());
//        service.borrowBook(professor.getId(), b4.getId());
//        service.borrowBook(professor.getId(), b5.getId());
//
//        Exception ex = assertThrows(IllegalStateException.class, () ->
//                service.borrowBook(professor.getId(), b6.getId()));
//        assertTrue(ex.getMessage().contains("Przekroczono limit"));
//    }
}
