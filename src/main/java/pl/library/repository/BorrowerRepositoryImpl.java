package pl.library.repository;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import org.bson.types.ObjectId;
import pl.library.entity.Book;
import pl.library.entity.Borrower;
import pl.library.service.LibraryInitializer;

import java.util.ArrayList;
import java.util.List;

public class BorrowerRepositoryImpl extends AbstractMongoRepository implements BorrowerRepository {

    private final MongoCollection<Borrower> collection;

    public BorrowerRepositoryImpl() {
        super();
        LibraryInitializer initializer = new LibraryInitializer(loanABookDB);
        initializer.createBorrowersCollection();
        collection = loanABookDB.getCollection("borrowers", Borrower.class);
    }

    public MongoCollection<Borrower> getMongoCollection(){
        return collection;
    }

    @Override
    public void add(Borrower borrower) {
        collection.insertOne(borrower);
    }

    @Override
    public Borrower findById(ObjectId id) {
        return collection.find(Filters.eq("_id", id)).first();
    }

    @Override
    public List<Borrower> findAll() {
        return collection.find().into(new ArrayList<>());
    }

    @Override
    public boolean hasBook(ObjectId id, ObjectId bookId) {
        return collection.find(
                Filters.and(
                    Filters.eq("_id", id),
                    Filters.eq("loans", bookId)
                )
        ).first() != null;
    }

    @Override
    public void delete(ObjectId id) {
        collection.deleteOne(Filters.eq("_id", id));
    }

    @Override
    public void updateLastName(ObjectId id, String lastName) {
        collection.updateOne(
                Filters.eq("_id", id),
                Updates.set("lastname", lastName)
        );
    }

    @Override
    public void addBorrowedBook(ObjectId borrowerId, ObjectId bookId) {
        collection.updateOne(
                Filters.eq("_id", borrowerId),
                Updates.push("loans", bookId)
        );
    }

    @Override
    public void removeBorrowedBook(ObjectId borrowerId, ObjectId bookId) {
        collection.updateOne(
                Filters.eq("_id", borrowerId),
                Updates.pull("loans", bookId)
        );
    }
}
