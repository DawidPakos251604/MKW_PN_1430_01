//package pl.library.service;
//
//
//import com.mongodb.client.MongoCollection;
//import org.bson.Document;
//import org.junit.jupiter.api.*;
//import pl.library.entity.*;
//import pl.library.kafka.KafkaProducerService;
//import pl.library.repository.*;
//
//import java.util.ArrayList;
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.Mockito.*;
//
//@TestInstance(TestInstance.Lifecycle.PER_CLASS)
//public class LibraryServiceTest {
//
//    private KafkaProducerService kafkaProducer;
//    private BookRepositoryImpl bookRepository;
//    private MongoCollection<Book> collectionBook;
//    private List<Book> backupDataBook;
//    private BorrowerRepositoryImpl borrowerRepository;
//    private MongoCollection<Borrower> collectionBorrower;
//    private List<Borrower> backupDataBorrower;
//    BorrowerType student = new Student();
//    BorrowerType professor = new Professor();
//    LibraryService libraryService;
//
//    @BeforeAll
//    void setUp() {
//        //Zrobenie kopi danych przed testami, aby operować w testach na pustej bazie
//        bookRepository = new BookRepositoryImpl();
//        collectionBook = bookRepository.getMongoCollection();
//        backupDataBook = collectionBook.find().into(new ArrayList<>());
//        collectionBook.deleteMany(new Document());
//
//        borrowerRepository = new BorrowerRepositoryImpl();
//        collectionBorrower = borrowerRepository.getMongoCollection();
//        backupDataBorrower = collectionBorrower.find().into(new ArrayList<>());
//        collectionBorrower.deleteMany(new Document());
//
//        kafkaProducer = mock(KafkaProducerService.class);
//        libraryService = new LibraryService(a
//                bookRepository,
//                borrowerRepository,
//                kafkaProducer
//        );
//    }
//
//    @AfterEach
//    void clean() {
//        collectionBook.deleteMany(new Document());
//        collectionBorrower.deleteMany(new Document());
//    }
//
//    @AfterAll
//    void tearDown() {
//        //Przywrócenie po testach pierwotnego stanu bazy danych
//        if (!backupDataBook.isEmpty()) {
//            collectionBook.insertMany(backupDataBook);
//        }
//        bookRepository.close();
//
//        if (!backupDataBook.isEmpty()) {
//            collectionBorrower.insertMany(backupDataBorrower);
//        }
//        borrowerRepository.close();
//    }
//
//    @Test
//    void testSimpleBorrowRemoveBook() {
//        Book book = new Book("Pan Tadeusz", 0);
//        Borrower borrower = new Borrower("Anna", "Kowalska", student);
//        bookRepository.add(book);
//        borrowerRepository.add(borrower);
//
//        assertFalse(borrowerRepository.hasBook(borrower.getId(), book.getId()));
//
//        libraryService.borrowBook(
//                borrower.getId(),
//                book.getId(),
//                "Test Library"
//        );
//
//        assertTrue(borrowerRepository.hasBook(borrower.getId(), book.getId()));
//
//        libraryService.returnBook(borrower.getId(), book.getId());
//
//        assertFalse(borrowerRepository.hasBook(borrower.getId(), book.getId()));
//    }
//
//    @Test
//    void testBorrowBorrowedBook() {
//        Book book = new Book("Pan Tadeusz", 0);
//        Borrower borrower1 = new Borrower("Anna", "Kowalska", student);
//        Borrower borrower2 = new Borrower("Anna", "Kowalska", professor);
//        bookRepository.add(book);
//        borrowerRepository.add(borrower1);
//        borrowerRepository.add(borrower2);
//
//        libraryService.borrowBook(borrower1.getId(), book.getId(), "Test Library");
//
//        assertTrue(borrowerRepository.hasBook(borrower1.getId(), book.getId()));
//        assertFalse(borrowerRepository.hasBook(borrower2.getId(), book.getId()));
//
//        Exception ex1 = assertThrows(IllegalStateException.class, () ->
//                libraryService.borrowBook(borrower1.getId(), book.getId(), "Test Library"));
//        assertTrue(ex1.getMessage().contains("wypożyczona"));
//
//        Exception ex2 = assertThrows(IllegalStateException.class, () ->
//                libraryService.borrowBook(borrower2.getId(), book.getId(), "Test Library"));
//        assertTrue(ex2.getMessage().contains("wypożyczona"));
//    }
//
//    @Test
//    void testReturnNotBorrowedBook() {
//        Book book1 = new Book("Pan Tadeusz", 0);
//        Book book2 = new Book("Pan Tadeusz", 0);
//        Borrower borrower1 = new Borrower("Anna", "Kowalska", student);
//        Borrower borrower2 = new Borrower("Anna", "Kowalska", professor);
//        bookRepository.add(book1);
//        borrowerRepository.add(borrower1);
//        bookRepository.add(book2);
//        borrowerRepository.add(borrower2);
//
//        libraryService.borrowBook(borrower1.getId(), book1.getId(), "Test Library");
//
//        assertTrue(borrowerRepository.hasBook(borrower1.getId(), book1.getId()));
//        assertFalse(borrowerRepository.hasBook(borrower2.getId(), book1.getId()));
//        assertFalse(borrowerRepository.hasBook(borrower1.getId(), book2.getId()));
//
//        Exception ex1 = assertThrows(IllegalStateException.class, () ->
//                libraryService.returnBook(borrower2.getId(), book1.getId()));
//        assertTrue(ex1.getMessage().contains("Książka nie jest wypożyczona przez tego czytelnika"));
//        Exception ex2 = assertThrows(IllegalStateException.class, () ->
//                libraryService.returnBook(borrower1.getId(), book2.getId()));
//        assertTrue(ex2.getMessage().contains("Książka nie jest wypożyczona"));
//
//        libraryService.returnBook(borrower1.getId(), book1.getId());
//        assertFalse(borrowerRepository.hasBook(borrower1.getId(), book1.getId()));
//
//        Exception ex3 = assertThrows(IllegalStateException.class, () ->
//                libraryService.returnBook(borrower1.getId(), book1.getId()));
//        assertTrue(ex3.getMessage().contains("Książka nie jest wypożyczona"));
//    }
//
//    @Test
//    void testNotExisting() {
//        Book book1 = new Book("Pan Tadeusz", 0);
//        Book book2 = new Book("Pan Tadeusz", 0);
//        Borrower borrower1 = new Borrower("Anna", "Kowalska", student);
//        Borrower borrower2 = new Borrower("Anna", "Kowalska", professor);
//        bookRepository.add(book1);
//        borrowerRepository.add(borrower1);
//
//        Exception ex1 = assertThrows(IllegalArgumentException.class, () ->
//                libraryService.borrowBook(borrower2.getId(), book1.getId(), "Test Library"));
//        assertTrue(ex1.getMessage().contains("Nie znaleziono czytelnika"));
//        assertTrue(bookRepository.isAvailable(book1.getId()));
//
//        Exception ex2 = assertThrows(IllegalArgumentException.class, () ->
//                libraryService.borrowBook(borrower1.getId(), book2.getId(), "Test Library"));
//        assertTrue(ex2.getMessage().contains("Nie znaleziono książki"));
//        assertTrue(bookRepository.isAvailable(book1.getId()));
//
//        libraryService.borrowBook(borrower1.getId(), book1.getId(), "Test Library");
//        assertFalse(bookRepository.isAvailable(book1.getId()));
//
//
//        Exception ex3 = assertThrows(IllegalArgumentException.class, () ->
//                libraryService.returnBook(borrower2.getId(), book1.getId()));
//        assertTrue(ex3.getMessage().contains("Nie znaleziono czytelnika"));
//        assertFalse(bookRepository.isAvailable(book1.getId()));
//
//        Exception ex4 = assertThrows(IllegalArgumentException.class, () ->
//                libraryService.returnBook(borrower1.getId(), book2.getId()));
//        assertTrue(ex4.getMessage().contains("Nie znaleziono książki"));
//        assertFalse(bookRepository.isAvailable(book1.getId()));
//
//        libraryService.returnBook(borrower1.getId(), book1.getId());
//        assertFalse(borrowerRepository.hasBook(borrower1.getId(), book1.getId()));
//    }
//
//    @Test
//    void testStudentMaxBorrows() {
//        Book book1 = new Book("Pan Tadeusz", 0);
//        Book book2 = new Book("Pan Mickiewicz", 0);
//        Book book3 = new Book("Pan Alkohol", 0);
//        Book book4 = new Book("Pan Profesor", 0);
//        Borrower borrower = new Borrower("Anna", "Kowalska", student);
//        bookRepository.add(book1);
//        bookRepository.add(book2);
//        bookRepository.add(book3);
//        bookRepository.add(book4);
//        borrowerRepository.add(borrower);
//
//        libraryService.borrowBook(borrower.getId(), book1.getId(), "Test Library");
//        libraryService.borrowBook(borrower.getId(), book2.getId(), "Test Library");
//        libraryService.borrowBook(borrower.getId(), book3.getId(), "Test Library");
//
//        Exception ex1 = assertThrows(IllegalStateException.class, () ->
//                libraryService.borrowBook(borrower.getId(), book4.getId(), "Test Library"));
//        assertTrue(ex1.getMessage().contains("Przekroczono limit wypożyczeń"));
//        assertTrue(bookRepository.isAvailable(book4.getId()));
//        assertFalse(borrowerRepository.hasBook(borrower.getId(), book4.getId()));
//
//        libraryService.returnBook(borrower.getId(), book3.getId());
//        libraryService.borrowBook(borrower.getId(), book4.getId(), "Test Library");
//        assertFalse(bookRepository.isAvailable(book4.getId()));
//        assertTrue(borrowerRepository.hasBook(borrower.getId(), book4.getId()));
//    }
//
//    @Test
//    void testProfessorMaxBorrows() {
//        Book book1 = new Book("Pan Tadeusz", 0);
//        Book book2 = new Book("Pan Mickiewicz", 0);
//        Book book3 = new Book("Pan Alkohol", 0);
//        Book book4 = new Book("Pan Adam", 0);
//        Book book5 = new Book("Pan Ewa", 0);
//        Book book6 = new Book("Biblia", 0);
//        Borrower borrower = new Borrower("Anna", "Kowalska", professor);
//        bookRepository.add(book1);
//        bookRepository.add(book2);
//        bookRepository.add(book3);
//        bookRepository.add(book4);
//        bookRepository.add(book5);
//        bookRepository.add(book6);
//        borrowerRepository.add(borrower);
//
//        libraryService.borrowBook(borrower.getId(), book1.getId(), "Test Library");
//        libraryService.borrowBook(borrower.getId(), book2.getId(), "Test Library");
//        libraryService.borrowBook(borrower.getId(), book3.getId(), "Test Library");
//        libraryService.borrowBook(borrower.getId(), book4.getId(), "Test Library");
//        libraryService.borrowBook(borrower.getId(), book5.getId(), "Test Library");
//
//        Exception ex1 = assertThrows(IllegalStateException.class, () ->
//                libraryService.borrowBook(borrower.getId(), book6.getId(), "Test Library"));
//        assertTrue(ex1.getMessage().contains("Przekroczono limit wypożyczeń"));
//        assertTrue(bookRepository.isAvailable(book6.getId()));
//        assertFalse(borrowerRepository.hasBook(borrower.getId(), book6.getId()));
//
//        libraryService.returnBook(borrower.getId(), book3.getId());
//        libraryService.borrowBook(borrower.getId(), book6.getId(), "Test Library");
//        assertFalse(bookRepository.isAvailable(book6.getId()));
//        assertTrue(borrowerRepository.hasBook(borrower.getId(), book6.getId()));
//    }
//
//}
