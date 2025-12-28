package pl.library.repository;

import org.junit.jupiter.api.*;
import pl.library.entity.Book;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class BookRepositoryTest {

    private BookRepository bookRepository;

    @BeforeAll
    void setup() {
        // Tworzymy repozytorium i tabele
        bookRepository = new BookRepository(true);
    }

    @AfterAll
    void teardown() throws Exception {
        if (bookRepository != null) {
            bookRepository.close();
        }
    }

    @Test
    void testCount() {
        assertDoesNotThrow(() -> {
            long count = bookRepository.count();
            System.out.println("Current book count: " + count);
        });
    }

    @Test
    void testBookCRUD() {
        UUID bookId = UUID.randomUUID();
        Book book = new Book(bookId, "Test Book", 5);

        // CREATE
        assertDoesNotThrow(() -> bookRepository.insertBook(book));

        // READ
        Book fetched = bookRepository.findById(bookId);
        assertNotNull(fetched);
        assertEquals("Test Book", fetched.getTitle());
        assertEquals(5, fetched.getAvailable());

        // UPDATE
        Book updatedBook = new Book(bookId, "Updated Book", 3);
        assertDoesNotThrow(() -> bookRepository.updateBook(updatedBook));

        Book fetchedUpdated = bookRepository.findById(bookId);
        assertNotNull(fetchedUpdated);
        assertEquals("Updated Book", fetchedUpdated.getTitle());
        assertEquals(3, fetchedUpdated.getAvailable());

        // DELETE
        assertDoesNotThrow(() -> bookRepository.deleteBook(updatedBook));
        Book deleted = bookRepository.findById(bookId);
        assertNull(deleted);
    }

    @Test
    void testGetAllBooks() {
        Book book1 = new Book(UUID.randomUUID(), "Book 1", 2);
        Book book2 = new Book(UUID.randomUUID(), "Book 2", 4);

        bookRepository.insertBook(book1);
        bookRepository.insertBook(book2);

        List<Book> allBooks = bookRepository.getAllBooks();
        assertTrue(allBooks.size() >= 2);

        // Sprzątanie
        bookRepository.deleteBook(book1);
        bookRepository.deleteBook(book2);
    }

    @Test
    void testBookDocumentStructure() {
        UUID id = UUID.randomUUID();
        Book book = new Book(id, "Structure Test", 10);
        bookRepository.insertBook(book);

        var session = AbstractCassandraRepository.getDatabase();
        var row = session.execute(
                "SELECT * FROM book WHERE book_id = " + id
        ).one();

        assertNotNull(row);
        assertEquals(id, row.getUuid("book_id"));
        assertEquals("Structure Test", row.getString("title"));
        assertEquals(10, row.getInt("available"));

        bookRepository.deleteBook(book);
    }

}
