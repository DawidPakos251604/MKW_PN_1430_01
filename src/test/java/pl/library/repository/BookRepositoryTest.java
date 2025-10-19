package pl.library.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.junit.jupiter.api.*;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import pl.library.entity.Book;

import static org.junit.jupiter.api.Assertions.*;

@Testcontainers
public class BookRepositoryTest {

    @Container
    public static PostgreSQLContainer<?> postgresContainer =
            new PostgreSQLContainer<>("postgres:17")
                    .withDatabaseName("testdb")
                    .withUsername("test")
                    .withPassword("test");

    private static EntityManagerFactory emf;
    private EntityManager em;
    private BookRepositoryImpl repository;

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

        repository = new BookRepositoryImpl();
        injectEntityManager(repository, em);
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
    void testSaveAndFindBook() {
        Book book = new Book("Pan Tadeusz");
        repository.save(book);

        Book found = repository.findByTitle("Pan Tadeusz");
        assertNotNull(found);
        assertEquals("Pan Tadeusz", found.getTitle());
    }

    @Test
    void testFindAll() {
        repository.save(new Book("Book 1"));
        repository.save(new Book("Book 2"));

        assertEquals(2, repository.findAll().size());
    }
}