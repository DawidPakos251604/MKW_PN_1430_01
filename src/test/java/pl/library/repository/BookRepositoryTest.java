//package pl.library.repository;
//
//import jakarta.persistence.EntityManager;
//import jakarta.persistence.EntityManagerFactory;
//import jakarta.persistence.Persistence;
//import org.junit.jupiter.api.*;
//import pl.library.entity.BookMgd;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//public class BookRepositoryTest {
//
//    private static EntityManagerFactory emf;
//    private EntityManager em;
//    private BookRepositoryImpl repository;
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
//    @BeforeAll
//    static void initFactory() {
//        emf = Persistence.createEntityManagerFactory("LibraryBaseTest");
//    }
//
//    @BeforeEach
//    void setup() {
//        em = emf.createEntityManager();
//        em.getTransaction().begin();
//
//        repository = new BookRepositoryImpl();
//        injectEntityManager(repository, em);
//    }
//
//    @AfterEach
//    void tearDown() {
//        if (em.getTransaction().isActive()) {
//            em.getTransaction().rollback();
//        }
//        em.close();
//    }
//
//    @AfterAll
//    static void closeFactory() {
//        if (emf.isOpen()) emf.close();
//    }
//
//    @Test
//    void testSaveAndFindBook() {
//        BookMgd book = new BookMgd("Pan Tadeusz");
//        repository.save(book);
//
//        BookMgd found = repository.findByTitle("Pan Tadeusz");
//        assertNotNull(found);
//        assertEquals("Pan Tadeusz", found.getTitle());
//    }
//
//    @Test
//    void testFindAll() {
//        repository.save(new BookMgd("Book 1"));
//        repository.save(new BookMgd("Book 2"));
//
//        assertEquals(2, repository.findAll().size());
//    }
//}