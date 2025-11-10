package pl.library.repository;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import org.bson.types.ObjectId;
import pl.library.entity.Book;
import pl.library.service.LibraryInitializer;

import java.util.ArrayList;
import java.util.List;

public class BookRepositoryImpl extends AbstractMongoRepository implements BookRepository {

    private final MongoCollection<Book> collection;

    public BookRepositoryImpl() {
        super();
        LibraryInitializer initializer = new LibraryInitializer(loanABookDB);
        initializer.createBooksCollection();
        collection = loanABookDB.getCollection("books", Book.class);
    }

    public MongoCollection<Book> getMongoCollection(){
        return collection;
    }

    public MongoClient getMongoClient(){
        return mongoClient;
    }

    @Override
    public void add(Book book) {
        collection.insertOne(book);
    }

    @Override
    public Book findById(ObjectId id) {
        return collection.find(Filters.eq("_id", id)).first();
    }

    @Override
    public Book findByTitle(String title) {
        return collection.find(Filters.eq("title", title)).first();
    }

    @Override
    public List<Book> findAll() {
        return collection.find().into(new ArrayList<>());
    }

    @Override
    public boolean isAvailable(ObjectId id) {
        return collection.find(
            Filters.and(
                Filters.eq("_id", id),
                Filters.eq("available", 0)
            )
        ).first() != null;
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
