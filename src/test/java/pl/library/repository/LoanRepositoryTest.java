package pl.library.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.junit.jupiter.api.*;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import pl.library.entity.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@Testcontainers
public class LoanRepositoryTest {

    @Container
    public static PostgreSQLContainer<?> postgresContainer =
            new PostgreSQLContainer<>("postgres:17")
                    .withDatabaseName("testdb")
                    .withUsername("test")
                    .withPassword("test");

    private static EntityManagerFactory emf;
    private EntityManager em;
    private LoanRepositoryImpl repository;

    private Book book;
    private Student borrower;

    private void injectEntityManager(Object repo, EntityManager em) {
        try {
            var field = repo.getClass().getDeclaredField("em");
            field.setAccessible(true);
            field.set(repo, em);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @BeforeAll
    static void initFactory() {
        emf = Persistence.createEntityManagerFactory("LibraryBaseTest");
    }

    @BeforeEach
    void setup() {
        em = emf.createEntityManager();
        em.getTransaction().begin();

        repository = new LoanRepositoryImpl();
        injectEntityManager(repository, em);

        book = new Book("Java Concurrency");
        borrower = new Student("Adam", "Nowak");
        em.persist(book);
        em.persist(borrower);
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

    @Test
    void testSaveAndFindByBookId() {
        Loan loan = new Loan(borrower, book);
        repository.save(loan);

        List<Loan> result = repository.findByBookId(book.getId());
        assertEquals(1, result.size());
        assertEquals(book.getId(), result.get(0).getBook().getId());
    }
}
