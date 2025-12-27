package pl.library.entity;

import com.datastax.oss.driver.api.mapper.annotations.CqlName;
import com.datastax.oss.driver.api.mapper.annotations.Entity;
import com.datastax.oss.driver.api.mapper.annotations.PartitionKey;
import com.datastax.oss.driver.api.mapper.annotations.PropertyStrategy;
import com.datastax.oss.driver.api.mapper.entity.naming.GetterStyle;
import java.util.UUID;

import pl.library.consts.CassandraConsts;

@Entity(defaultKeyspace = CassandraConsts.DEFAULT_NAMESPACE)
@CqlName(CassandraConsts.BOOK_TABLE_NAME)
@PropertyStrategy(mutable = false, getterStyle = GetterStyle.JAVABEANS)
public class Book {

    @CqlName(CassandraConsts.BOOK_ID_NAME)
    @PartitionKey
    private UUID bookId;

    @CqlName(CassandraConsts.BOOK_TITLE_NAME)
    private String title;

    @CqlName(CassandraConsts.BOOK_AVAILABLE_NAME)
    private int available;

    public Book() {}

    public Book(UUID bookId, String title, int available) {
        this.bookId = bookId;
        this.title = title;
        this.available = available;
    }

    public UUID getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public int getAvailable() {
        return available;
    }
}