package pl.library.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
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
        em.getTransaction().begin(); // start transakcji dla testu

        service = new LibraryService();
        var f = LibraryService.class.getDeclaredField("em");
        f.setAccessible(true);
        f.set(service, em);

        // Dodanie danych testowych
        book = new Book("Clean Code");
        student = new Student("Jan", "Kowalski");
        professor = new Professor("Anna", "Nowak");

        em.persist(book);
        em.persist(student);
        em.persist(professor);
    }

    @AfterEach
    void tearDown() {
        if (em.getTransaction().isActive()) {
            em.getTransaction().rollback();
        }
        em.close();
    }

    @AfterAll
    static void closeFactory() {
        if (emf.isOpen()) {
            emf.close();
        }
    }

    @Test
    void testBorrowBookSuccess() {
        service.borrowBook(student.getId(), book.getId());

        Book persisted = em.find(Book.class, book.getId());
        assertFalse(persisted.isAvailable(), "Book should be unavailable after borrowing");
    }

    @Test
    void testReturnBookMakesItAvailable() {
        service.borrowBook(student.getId(), book.getId());
        service.returnBook(book.getId());

        Book persisted = em.find(Book.class, book.getId());
        assertTrue(persisted.isAvailable(), "Book should be available after return");
    }

    @Test
    void testBorrowBookTwiceThrowsException() {
        service.borrowBook(student.getId(), book.getId());

        Exception ex = assertThrows(IllegalStateException.class, () -> {
            service.borrowBook(professor.getId(), book.getId());
        });

        assertTrue(ex.getMessage().contains("już wypożyczona"));
    }

    @Test
    void testStudentCannotExceedMaxBorrows() {
        Book b1 = new Book("Book 1");
        Book b2 = new Book("Book 2");
        Book b3 = new Book("Book 3");
        Book b4 = new Book("Book 4"); // przekracza limit

        em.persist(b1);
        em.persist(b2);
        em.persist(b3);
        em.persist(b4);

        // Wypożyczanie maksymalnej liczby książek
        service.borrowBook(student.getId(), b1.getId());
        service.borrowBook(student.getId(), b2.getId());
        service.borrowBook(student.getId(), b3.getId());

        // Próba wypożyczenia czwartej książki powinna rzucić wyjątek
        Exception ex = assertThrows(IllegalStateException.class, () -> {
            service.borrowBook(student.getId(), b4.getId());
        });

        assertTrue(ex.getMessage().contains("Przekroczono limit"));
    }

    @Test
    void testProfessorCannotExceedMaxBorrows() {
        Book b1 = new Book("Book 1");
        Book b2 = new Book("Book 2");
        Book b3 = new Book("Book 3");
        Book b4 = new Book("Book 4");
        Book b5 = new Book("Book 5");
        Book b6 = new Book("Book 6"); // przekracza limit

        em.persist(b1);
        em.persist(b2);
        em.persist(b3);
        em.persist(b4);
        em.persist(b5);
        em.persist(b6);

        // Wypożyczanie maksymalnej liczby książek
        service.borrowBook(professor.getId(), b1.getId());
        service.borrowBook(professor.getId(), b2.getId());
        service.borrowBook(professor.getId(), b3.getId());
        service.borrowBook(professor.getId(), b4.getId());
        service.borrowBook(professor.getId(), b5.getId());

        // Próba wypożyczenia szóstej książki powinna rzucić wyjątek
        Exception ex = assertThrows(IllegalStateException.class, () -> {
            service.borrowBook(professor.getId(), b6.getId());
        });

        assertTrue(ex.getMessage().contains("Przekroczono limit"));
    }
}
