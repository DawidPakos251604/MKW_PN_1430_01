//package pl.library.repository;
//
//import jakarta.persistence.EntityManager;
//import jakarta.persistence.EntityManagerFactory;
//import jakarta.persistence.Persistence;
//import org.junit.jupiter.api.*;
//import pl.library.entity.*;
//
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//public class LoanRepositoryTest {
//
//    private static EntityManagerFactory emf;
//    private EntityManager em;
//    private LoanRepositoryImpl repository;
//
//    private BookMgd book;
//    private StudentMgd borrower;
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
//        repository = new LoanRepositoryImpl();
//        injectEntityManager(repository, em);
//
//        book = new BookMgd("Java Concurrency");
//        borrower = new StudentMgd("Adam", "Nowak");
//        em.persist(book);
//        em.persist(borrower);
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
//    void testSaveAndFindByBookId() {
//        LoanMgd loan = new LoanMgd(borrower, book);
//        repository.save(loan);
//
//        List<LoanMgd> result = repository.findByBookId(book.getId());
//        assertEquals(1, result.size());
//        assertEquals(book.getId(), result.get(0).getBook().getId());
//    }
//}
