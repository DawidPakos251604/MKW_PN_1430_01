package pl.library.repository;

import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import org.bson.codecs.configuration.CodecRegistries;
import org.bson.types.ObjectId;
import pl.library.entity.BookMgd;
import pl.library.service.LibraryInitializer;

import java.util.ArrayList;
import java.util.List;

public class BookRepositoryImpl extends AbstractMongoRepository implements BookRepository {

    private final MongoCollection<BookMgd> collection;

    public BookRepositoryImpl() {
        super();
        LibraryInitializer initializer = new LibraryInitializer(loanABookDB);
        initializer.createBooksCollection();
        collection = loanABookDB
                .getCollection("books", BookMgd.class)
                .withCodecRegistry(pojoCodecRegistry);
    }


    public MongoClient getMongoClient(){
        return mongoClient;
    }

    @Override
    public void add(BookMgd book) {
        collection.insertOne(book);
    }

    @Override
    public BookMgd findById(ObjectId id) {
        return collection.find(Filters.eq("_id", id)).first();
    }

    @Override
    public BookMgd findByTitle(String title) {
        return collection.find(Filters.eq("title", title)).first();
    }

    @Override
    public List<BookMgd> findAll() {
        return collection.find().into(new ArrayList<>());
    }

    @Override
    public void updateTitle(ObjectId id, String newTitle) {
        collection.updateOne(
                Filters.eq("_id", id),
                Updates.set("title", newTitle)
        );
    }

    @Override
    public void delete(ObjectId id) {
        collection.deleteOne(Filters.eq("_id", id));
    }

    public void decreaseAvailable(ObjectId bookId) {
        collection.updateOne(
                Filters.eq("_id", bookId),
                Updates.inc("available", -1)
        );
    }

    public void increaseAvailable(ObjectId bookId) {
        collection.updateOne(
                Filters.eq("_id", bookId),
                Updates.inc("available", +1)
        );
    }

}
