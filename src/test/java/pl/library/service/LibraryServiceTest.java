package pl.library.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.junit.jupiter.api.*;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import pl.library.entity.*;
import pl.library.repository.*;

import static org.junit.jupiter.api.Assertions.*;

@Testcontainers
public class LibraryServiceTest {

    @Container
    public static PostgreSQLContainer<?> postgresContainer =
            new PostgreSQLContainer<>("postgres:17")
                    .withDatabaseName("testdb")
                    .withUsername("test")
                    .withPassword("test");

    private static EntityManagerFactory emf;
    private EntityManager em;
    private LibraryService service;

    private Book book;
    private Student student;
    private Professor professor;

    private BookRepositoryImpl bookRepo;
    private BorrowerRepositoryImpl borrowerRepo;
    private LoanRepositoryImpl loanRepo;

    @BeforeAll
    static void initFactory() {
        emf = Persistence.createEntityManagerFactory("LibraryBaseTest");
    }

    @BeforeEach
    void setupData() {
        em = emf.createEntityManager();
        em.getTransaction().begin();

        // repozytoria
        bookRepo = new BookRepositoryImpl();
        borrowerRepo = new BorrowerRepositoryImpl();
        loanRepo = new LoanRepositoryImpl();
        injectEntityManager(bookRepo, em);
        injectEntityManager(borrowerRepo, em);
        injectEntityManager(loanRepo, em);

        service = new LibraryService(bookRepo, borrowerRepo, loanRepo);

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
        if (emf.isOpen()) emf.close();
    }

    private void injectEntityManager(Object repo, EntityManager em) {
        try {
            var field = repo.getClass().getDeclaredField("em");
            field.setAccessible(true);
            field.set(repo, em);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void testBorrowBookSuccess() {
        service.borrowBook(student.getId(), book.getId());
        Book persisted = bookRepo.find(book.getId());
        assertFalse(persisted.isAvailable());
    }

    @Test
    void testReturnBookMakesItAvailable() {
        service.borrowBook(student.getId(), book.getId());
        service.returnBook(book.getId());
        Book persisted = bookRepo.find(book.getId());
        assertTrue(persisted.isAvailable());
    }

    @Test
    void testBorrowBookTwiceThrowsException() {
        service.borrowBook(student.getId(), book.getId());
        Exception ex = assertThrows(IllegalStateException.class, () ->
                service.borrowBook(professor.getId(), book.getId()));
        assertTrue(ex.getMessage().contains("wypożyczona"));
    }

    @Test
    void testStudentCannotExceedMaxBorrows() {
        Book b1 = new Book("Book 1");
        Book b2 = new Book("Book 2");
        Book b3 = new Book("Book 3");
        Book b4 = new Book("Book 4");
        em.persist(b1); em.persist(b2); em.persist(b3); em.persist(b4);

        service.borrowBook(student.getId(), b1.getId());
        service.borrowBook(student.getId(), b2.getId());
        service.borrowBook(student.getId(), b3.getId());

        Exception ex = assertThrows(IllegalStateException.class, () ->
                service.borrowBook(student.getId(), b4.getId()));
        assertTrue(ex.getMessage().contains("Przekroczono limit"));
    }

    @Test
    void testProfessorCannotExceedMaxBorrows() {
        Book b1 = new Book("Book 1");
        Book b2 = new Book("Book 2");
        Book b3 = new Book("Book 3");
        Book b4 = new Book("Book 4");
        Book b5 = new Book("Book 5");
        Book b6 = new Book("Book 6");
        em.persist(b1); em.persist(b2); em.persist(b3);
        em.persist(b4); em.persist(b5); em.persist(b6);

        service.borrowBook(professor.getId(), b1.getId());
        service.borrowBook(professor.getId(), b2.getId());
        service.borrowBook(professor.getId(), b3.getId());
        service.borrowBook(professor.getId(), b4.getId());
        service.borrowBook(professor.getId(), b5.getId());

        Exception ex = assertThrows(IllegalStateException.class, () ->
                service.borrowBook(professor.getId(), b6.getId()));
        assertTrue(ex.getMessage().contains("Przekroczono limit"));
    }
}
