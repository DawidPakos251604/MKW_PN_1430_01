package pl.library.repository.dao;

import com.datastax.oss.driver.api.mapper.annotations.*;
import pl.library.entity.Book;

@Dao
public interface BookDao {

    @StatementAttributes(consistencyLevel = "QUORUM")
    @Insert
    void insert();

//    Book findByTitle();

//    List<Book> findAll();

//    Book findById(ObjectId id);

    @StatementAttributes(consistencyLevel = "QUORUM")
    @Delete
    void delete();

    @StatementAttributes(consistencyLevel = "QUORUM")
    @Update
    void update();
}
