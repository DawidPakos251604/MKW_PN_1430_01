package pl.library.repository;

import org.bson.types.ObjectId;
import pl.library.entity.BorrowerMgd;

import java.time.OffsetDateTime;
import java.util.Date;
import java.util.List;

public interface BorrowerRepository {
    void add(BorrowerMgd borrower);
    BorrowerMgd findById(ObjectId id);
    List<BorrowerMgd> findAll();
    void delete(ObjectId id);
    void updateLastName(ObjectId id, String lastName);
    void addBorrowedBook(ObjectId id, ObjectId bookId, OffsetDateTime loanDate);
    void removeBorrowedBook(ObjectId id, ObjectId bookId);
}
