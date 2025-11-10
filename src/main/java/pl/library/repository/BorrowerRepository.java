package pl.library.repository;

import org.bson.types.ObjectId;
import pl.library.entity.Borrower;

import java.util.List;

public interface BorrowerRepository {
    void add(Borrower borrower);
    Borrower findById(ObjectId id);
    List<Borrower> findAll();
    void delete(ObjectId id);
    boolean hasBook(ObjectId id, ObjectId bookId);
    void updateLastName(ObjectId id, String lastName);
    void addBorrowedBook(ObjectId id, ObjectId bookId);
    void removeBorrowedBook(ObjectId id, ObjectId bookId);
}
