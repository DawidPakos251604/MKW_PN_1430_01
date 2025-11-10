package pl.library.repository;

import com.mongodb.client.MongoCollection;
import org.bson.Document;
import org.junit.jupiter.api.*;
import pl.library.entity.*;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class BookRepositoryTest {

    private BookRepositoryImpl bookRepository;
    private MongoCollection<Book> collectionBook;
    private List<Book> backupDataBook;

    @BeforeAll
    void setUp() {
        bookRepository = new BookRepositoryImpl();
        collectionBook = bookRepository.getMongoCollection();
        backupDataBook = collectionBook.find().into(new ArrayList<>());
        collectionBook.deleteMany(new Document());
    }

    @AfterEach
    void clean() {
        collectionBook.deleteMany(new Document());
    }

    @AfterAll
    void tearDown() {
        if (!backupDataBook.isEmpty()) {
            collectionBook.insertMany(backupDataBook);
        }
        bookRepository.close();
    }

    @Test
    void testAddAndFind() {
        Book book = new Book("Pan Tadeusz", 0);
        bookRepository.add(book);

        Book found = bookRepository.findById(book.getId());
        assertNotNull(found);
        assertEquals("Pan Tadeusz", found.getTitle());
        assertEquals(0 , found.isAvailable());
        assertEquals(book.getId(), found.getId());
        assertEquals(book, found);
    }

    @Test
    void testFindBookTitle() {
        Book book = new Book("Pan Tadeusz", 0);
        bookRepository.add(book);

        Book foundTitle = bookRepository.findByTitle("Pan Tadeusz");
        assertNotNull(foundTitle);
        assertEquals("Pan Tadeusz", foundTitle.getTitle());
        assertEquals(book.getTitle(), foundTitle.getTitle());
    }

    @Test
    void testFindAll() {
        bookRepository.add(new Book("Book 1",0));
        bookRepository.add(new Book("Book 2", 1));

        assertEquals(2, bookRepository.findAll().size());
    }

    @Test
    void testUpdateTtle() {
        Book book = new Book("Pan Tadeusz", 0);
        bookRepository.add(book);

        Book bookBefore = bookRepository.findById(book.getId());
        assertNotNull(bookBefore);
        assertEquals("Pan Tadeusz", bookBefore.getTitle());
        bookRepository.updateTitle(book.getId(), "Pan Mickiewicz");
        Book bookAfter = bookRepository.findById(book.getId());
        assertNotEquals(bookBefore.getTitle(), bookAfter.getTitle());
        assertEquals("Pan Mickiewicz", bookAfter.getTitle());
    }

    @Test
    void testDelete() {
        Book book = new Book("Pan Tadeusz", 0);
        bookRepository.add(book);
        assertEquals(1, bookRepository.findAll().size());

        Book bookBefore = bookRepository.findById(book.getId());
        assertNotNull(bookBefore);

        bookRepository.delete(book.getId());

        assertEquals(0, bookRepository.findAll().size());
        Book bookAfter = bookRepository.findById(book.getId());
        assertNull(bookAfter);
    }

    @Test
    void testIncreaseAvailable() {
        Book book = new Book("Pan Tadeusz", 0);
        bookRepository.add(book);

        Book bookBefore = bookRepository.findById(book.getId());
        assertNotNull(bookBefore);
        assertTrue(bookRepository.isAvailable(book.getId()));
        assertEquals(0, bookBefore.isAvailable());

        bookRepository.increaseAvailable(book.getId());

        Book bookAfter = bookRepository.findById(book.getId());
        assertNotNull(bookAfter);
        assertFalse(bookRepository.isAvailable(book.getId()));
        assertEquals(1, bookAfter.isAvailable());
    }

    @Test
    void testDecreaseAvailable() {
        Book book = new Book("Pan Tadeusz", 1);
        bookRepository.add(book);

        Book bookBefore = bookRepository.findById(book.getId());
        assertNotNull(bookBefore);
        assertFalse(bookRepository.isAvailable(book.getId()));
        assertEquals(1, bookBefore.isAvailable());

        bookRepository.decreaseAvailable(book.getId());

        Book bookAfter = bookRepository.findById(book.getId());
        assertNotNull(bookAfter);
        assertTrue(bookRepository.isAvailable(book.getId()));
        assertEquals(0, bookAfter.isAvailable());
    }

}
