//package pl.library.service;
//
//
//import org.junit.jupiter.api.*;
//import pl.library.entity.*;
//import pl.library.repository.*;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//public class LibraryServiceTest {
//
//    private static EntityManagerFactory emf;
//    private EntityManager em;
//    private LibraryService service;
//
//    private BookMgd book;
//    private StudentMgd student;
//    private ProfessorMgd professor;
//
//    private BookRepositoryImpl bookRepo;
//    private BorrowerRepositoryImpl borrowerRepo;
//    private LoanRepositoryImpl loanRepo;
//
//    @BeforeAll
//    static void initFactory() {
//        emf = Persistence.createEntityManagerFactory("LibraryBaseTest");
//    }
//
//    @BeforeEach
//    void setupData() {
//        em = emf.createEntityManager();
//        em.getTransaction().begin();
//
//        // repozytoria
//        bookRepo = new BookRepositoryImpl();
//        borrowerRepo = new BorrowerRepositoryImpl();
//        loanRepo = new LoanRepositoryImpl();
//        injectEntityManager(bookRepo, em);
//        injectEntityManager(borrowerRepo, em);
//        injectEntityManager(loanRepo, em);
//
//        service = new LibraryService(bookRepo, borrowerRepo, loanRepo);
//
//        book = new BookMgd("Clean Code");
//        student = new StudentMgd("Jan", "Kowalski");
//        professor = new ProfessorMgd("Anna", "Nowak");
//
//        em.persist(book);
//        em.persist(student);
//        em.persist(professor);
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
//}
