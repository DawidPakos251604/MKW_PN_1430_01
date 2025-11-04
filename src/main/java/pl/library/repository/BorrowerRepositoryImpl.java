package pl.library.repository;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import org.bson.types.ObjectId;
import pl.library.entity.BorrowerMgd;
import pl.library.entity.LoanMgd;
import pl.library.service.LibraryInitializer;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class BorrowerRepositoryImpl extends AbstractMongoRepository implements BorrowerRepository {

    private final MongoCollection<BorrowerMgd> collection;
    LibraryInitializer initializer = new LibraryInitializer(loanABookDB);

    public BorrowerRepositoryImpl() {
        initializer.createBorrowersCollection();
        collection = loanABookDB.getCollection("borrowers", BorrowerMgd.class);
    }

    @Override
    public void add(BorrowerMgd borrower) {
        collection.insertOne(borrower);
    }

    @Override
    public BorrowerMgd findById(ObjectId id) {
        return collection.find(Filters.eq("_id", id)).first();
    }

    @Override
    public List<BorrowerMgd> findAll() {
        return collection.find().into(new ArrayList<>());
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
    public void addBorrowedBook(ObjectId borrowerId, ObjectId bookId, OffsetDateTime loanDate) {
        //LoanMgd loan = new LoanMgd(bookId, loanDate);
        collection.updateOne(
                Filters.eq("_id", borrowerId),
                Updates.push("loans", bookId)
        );
        collection.updateOne(
                Filters.eq("_id", borrowerId),
                Updates.inc("currentlyBorrowedCount", +1)
        );
    }

    @Override
    public void removeBorrowedBook(ObjectId borrowerId, ObjectId bookId) {
        collection.updateOne(
                Filters.eq("_id", borrowerId),
                Updates.pull("loans", Filters.eq("bookId", bookId))
        );
        collection.updateOne(
                Filters.eq("_id", borrowerId),
                Updates.inc("currentlyBorrowedCount", -1)
        );
    }
}
