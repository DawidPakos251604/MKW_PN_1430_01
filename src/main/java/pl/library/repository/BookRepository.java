package pl.library.repository;

import com.mongodb.client.MongoClient;
import org.bson.types.ObjectId;
import pl.library.entity.Book;
import java.util.List;

public interface BookRepository {
    void add(Book book);
    Book findByTitle(String title);
    List<Book> findAll();
    Book findById(ObjectId id);
    boolean isAvailable(ObjectId id);
    void delete(ObjectId id);
    void updateTitle(ObjectId id, String newTitle);
    void decreaseAvailable(ObjectId bookId);
    void increaseAvailable(ObjectId bookId);
    MongoClient getMongoClient();
}
