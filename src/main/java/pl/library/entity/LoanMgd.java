package pl.library.entity;

import org.bson.codecs.pojo.annotations.BsonCreator;
import org.bson.codecs.pojo.annotations.BsonProperty;
import org.bson.types.ObjectId;

import java.util.Date;

public class LoanMgd {

    @BsonProperty("bookId")
    private final ObjectId bookId;

    @BsonProperty("borrowDate")
    private final Date borrowDate;

    @BsonCreator
    public LoanMgd(
            @BsonProperty("bookId") ObjectId bookId,
            @BsonProperty("borrowDate") Date borrowDate
    ) {
        this.bookId = bookId;
        this.borrowDate = borrowDate;
    }

    public ObjectId getBookId() {
        return bookId;
    }

    public Date getBorrowDate() {
        return borrowDate;
    }

    @Override
    public String toString() {
        return "LoanMgd{" +
                "bookId=" + bookId.toHexString() +
                ", borrowDate=" + borrowDate +
                '}';
    }
}
