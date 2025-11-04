package pl.library.repository;

import com.mongodb.client.MongoClient;
import org.bson.types.ObjectId;
import pl.library.entity.BookMgd;
import java.util.List;

public interface BookRepository {
    void add(BookMgd book);
    BookMgd findByTitle(String title);
    List<BookMgd> findAll();
    BookMgd findById(ObjectId id);
    void delete(ObjectId id);
    void updateTitle(ObjectId id, String newTitle);
    void decreaseAvailable(ObjectId bookId);
    void increaseAvailable(ObjectId bookId);
    MongoClient getMongoClient();
}
