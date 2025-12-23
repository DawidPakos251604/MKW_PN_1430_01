package pl.library.repository.dao;

import com.datastax.oss.driver.api.core.PagingIterable;
import com.datastax.oss.driver.api.mapper.annotations.*;
import pl.library.consts.CassandraConsts;
import pl.library.entity.Book;

import java.util.UUID;

@Dao
public interface BookDao {

    @StatementAttributes(consistencyLevel = "QUORUM")
    @Insert
    void insert(Book book);

    @StatementAttributes(consistencyLevel = "QUORUM")
    @Select/*("SELECT * FROM " + CassandraConsts.BOOK_TABLE_NAME)*/
    PagingIterable<Book> getAllBooks();

    @StatementAttributes(consistencyLevel = "QUORUM")
    @Select
    Book findById(UUID id);

    @StatementAttributes(consistencyLevel = "QUORUM")
    @Delete
    void delete(Book book);

    @StatementAttributes(consistencyLevel = "QUORUM")
    @Update
    void update(Book book);

    @StatementAttributes(consistencyLevel = "QUORUM")
    @Query("SELECT COUNT(*) FROM " + CassandraConsts.BOOK_TABLE_NAME)
    long count();
}
