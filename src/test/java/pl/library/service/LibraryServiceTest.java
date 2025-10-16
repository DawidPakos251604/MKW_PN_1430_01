package pl.library.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import org.junit.jupiter.api.*;
import pl.library.entity.*;

import static org.junit.jupiter.api.Assertions.*;

public class LibraryServiceTest {

    private static EntityManagerFactory emf;
    private EntityManager em;
    private LibraryService service;

    private Book book;
    private Student student;
    private Professor professor;

    @BeforeAll
    static void initFactory() {
        emf = Persistence.createEntityManagerFactory("LibraryBase");
    }

    @BeforeEach
    void setupData() throws Exception {
        em = emf.createEntityManager();

        service = new LibraryService();
        var f = LibraryService.class.getDeclaredField("em");
        f.setAccessible(true);
        f.set(service, em);

        EntityTransaction tx = em.getTransaction();
        tx.begin();

        // Czyszczenie danych
        em.createQuery("DELETE FROM Loan").executeUpdate();
        em.createQuery("DELETE FROM Book").executeUpdate();
        em.createQuery("DELETE FROM Borrower").executeUpdate();

        // Dodanie danych testowych
        book = new Book("Clean Code");
        student = new Student("Jan", "Kowalski");
        professor = new Professor("Anna", "Nowak");

        em.persist(book);
        em.persist(student);
        em.persist(professor);

        tx.commit();
    }

    @AfterEach
    void tearDown() {
        if (em.getTransaction().isActive()) {
            em.getTransaction().rollback();
        }
        em.close(); // zwalnia połączenie i zapobiega leakom
    }

    @AfterAll
    static void closeFactory() {
        if (emf.isOpen()) {
            emf.close();
        }
    }

    @Test
    void testBorrowBookSuccess() {
        EntityTransaction tx = em.getTransaction();
        tx.begin();

        service.borrowBook(student.getId(), book.getId());

        tx.commit();

        Book persisted = em.find(Book.class, book.getId());
        assertFalse(persisted.isAvailable(), "Book should be unavailable after borrowing");
    }

    @Test
    void testReturnBookMakesItAvailable() {
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        service.borrowBook(student.getId(), book.getId());
        tx.commit();

        tx = em.getTransaction();
        tx.begin();
        service.returnBook(book.getId());
        tx.commit();

        Book persisted = em.find(Book.class, book.getId());
        assertTrue(persisted.isAvailable(), "Book should be available after return");
    }

    @Test
    void testBorrowBookTwiceThrowsException() {
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        service.borrowBook(student.getId(), book.getId());
        tx.commit();

        Exception ex = assertThrows(IllegalStateException.class, () -> {
            EntityTransaction tx2 = em.getTransaction();
            tx2.begin();
            service.borrowBook(professor.getId(), book.getId());
            tx2.commit();
        });

        assertTrue(ex.getMessage().contains("już wypożyczona"));
    }

    @Test
    void testStudentCannotExceedMaxBorrows() {
        EntityTransaction tx = em.getTransaction();
        tx.begin();

        Book b1 = new Book("Book 1");
        Book b2 = new Book("Book 2");
        Book b3 = new Book("Book 3");
        Book b4 = new Book("Book 4"); // przekracza limit

        em.persist(b1);
        em.persist(b2);
        em.persist(b3);
        em.persist(b4);

        tx.commit();

        // Wypożyczanie maksymalnej liczby książek
        tx.begin();
        service.borrowBook(student.getId(), b1.getId());
        service.borrowBook(student.getId(), b2.getId());
        service.borrowBook(student.getId(), b3.getId());
        tx.commit();

        // Próba wypożyczenia czwartej książki powinna rzucić wyjątek
        Exception ex = assertThrows(IllegalStateException.class, () -> {
            EntityTransaction tx2 = em.getTransaction();
            tx2.begin();
            service.borrowBook(student.getId(), b4.getId());
            tx2.commit();
        });

        assertTrue(ex.getMessage().contains("Przekroczono limit"));
    }

    @Test
    void testProfessorCannotExceedMaxBorrows() {
        EntityTransaction tx = em.getTransaction();
        tx.begin();

        Book b1 = new Book("Book 1");
        Book b2 = new Book("Book 2");
        Book b3 = new Book("Book 3");
        Book b4 = new Book("Book 4");
        Book b5 = new Book("Book 5");
        Book b6 = new Book("Book 6");// przekracza limit

        em.persist(b1);
        em.persist(b2);
        em.persist(b3);
        em.persist(b4);
        em.persist(b5);
        em.persist(b6);

        tx.commit();

        // Wypożyczanie maksymalnej liczby książek
        tx.begin();
        service.borrowBook(professor.getId(), b1.getId());
        service.borrowBook(professor.getId(), b2.getId());
        service.borrowBook(professor.getId(), b3.getId());
        service.borrowBook(professor.getId(), b4.getId());
        service.borrowBook(professor.getId(), b5.getId());
        tx.commit();

        // Próba wypożyczenia czwartej książki powinna rzucić wyjątek
        Exception ex = assertThrows(IllegalStateException.class, () -> {
            EntityTransaction tx2 = em.getTransaction();
            tx2.begin();
            service.borrowBook(professor.getId(), b6.getId());
            tx2.commit();
        });

        assertTrue(ex.getMessage().contains("Przekroczono limit"));
    }
}
