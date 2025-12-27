package pl.library.repository;

import com.datastax.oss.driver.api.core.CqlSession;
import com.datastax.oss.driver.api.core.PagingIterable;
import com.datastax.oss.driver.api.core.cql.SimpleStatement;
import com.datastax.oss.driver.api.core.type.DataTypes;
import com.datastax.oss.driver.api.querybuilder.SchemaBuilder;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import pl.library.consts.CassandraConsts;
import pl.library.entity.Book;
import pl.library.repository.dao.BookDao;
import pl.library.repository.dao.BorrowerDao;
import pl.library.repository.mapper.BookMapper;
import pl.library.repository.mapper.BookMapperBuilder;
import pl.library.repository.mapper.BorrowerMapper;
import pl.library.repository.mapper.BorrowerMapperBuilder;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class BookRepository extends AbstractCassandraRepository {

    private final CqlSession session;
    protected static final Logger logger = LogManager.getLogger(BookRepository.class);

    public BookRepository() {
        this.session = AbstractCassandraRepository.getDatabase();
        createTables();
    }

    public BookRepository(boolean dropAndCreate) {
        this.session = AbstractCassandraRepository.getDatabase();
        if (dropAndCreate) {
            createTables();
        }
    }

    private void createTables() {

        SimpleStatement dropTableBook = SchemaBuilder.dropTable(CassandraConsts.BOOK_TABLE_NAME_CQL).ifExists().build();
        session.execute(dropTableBook);

        SimpleStatement createBookTable = SchemaBuilder.createTable(CassandraConsts.BOOK_TABLE_NAME_CQL)
                .ifNotExists()
                .withPartitionKey(CassandraConsts.BOOK_ID_NAME_CQL, DataTypes.UUID)
                .withColumn(CassandraConsts.BOOK_TITLE_NAME_CQL, DataTypes.TEXT)
                .withColumn(CassandraConsts.BOOK_AVAILABLE_NAME_CQL, DataTypes.INT)
                .build();

        session.execute(createBookTable);
    }

    public void insertBook(Book book) {
        try {
            BookMapper bookMapper = new BookMapperBuilder(session).build();
            BookDao bookDao = bookMapper.bookDao();
            bookDao.insert(book);
        } catch (Exception e) {
            logger.error(e);
        }
    }

    public void deleteBook(Book book) {
        try {
            BookMapper bookMapper = new BookMapperBuilder(session).build();
            BookDao bookDao = bookMapper.bookDao();
            bookDao.delete(book);
        } catch (Exception e) {
            logger.error(e);
        }
    }

    public void updateBook(Book book) {
        try {
            BookMapper bookMapper = new BookMapperBuilder(session).build();
            BookDao bookDao = bookMapper.bookDao();
            bookDao.update(book);
        } catch (Exception e) {
            logger.error(e);
        }
    }

    public Book findById(UUID bookId) {
        try {
            BookMapper bookMapper = new BookMapperBuilder(session).build();
            BookDao bookDao = bookMapper.bookDao();
            return bookDao.findById(bookId);
        } catch (Exception e) {
            logger.error(e);
            return null;
        }
    }

    public List<Book> getAllBooks() {
        List<Book> result = new ArrayList<>();
        try {
            BookMapper bookMapper = new BookMapperBuilder(session).build();
            BookDao bookDao = bookMapper.bookDao();
            PagingIterable<Book> books = bookDao.getAllBooks();
            for (Book book : books) {
                result.add(book);
            }
        } catch (Exception e) {
            logger.error(e);
        }
        return result;
    }

    public long count() {
        try {
            BookMapper bookMapper = new BookMapperBuilder(session).build();
            BookDao bookDao = bookMapper.bookDao();
            return bookDao.count();
        } catch (Exception e) {
            logger.error(e);
            return 0;
        }
    }

}
