package pl.library.entity;

import jakarta.validation.constraints.NotNull;
import org.bson.codecs.pojo.annotations.BsonCreator;
import org.bson.codecs.pojo.annotations.BsonProperty;

import java.time.OffsetDateTime;

public class LoanMgd extends AbstractEntityMgd {

    @NotNull
    @BsonProperty("borrower")
    private BorrowerMgd borrower;

    @NotNull
    @BsonProperty("book")
    private BookMgd book;

    @BsonProperty("borrowdate")
    private OffsetDateTime borrowDate;

    @BsonProperty("returndate")
    private OffsetDateTime returnDate;

    @BsonCreator
    public LoanMgd(
            @BsonProperty("_id") UniqueIdMgd entityId,
            @BsonProperty("borrower") BorrowerMgd borrower,
            @BsonProperty("book") BookMgd book,
            @BsonProperty("borrowdate") OffsetDateTime borrowDate,
            @BsonProperty("returndate") OffsetDateTime returnDate
    ) {
        super(entityId);
        this.borrower = borrower;
        this.book = book;
        this.borrowDate = borrowDate != null ? borrowDate : OffsetDateTime.now();
        this.returnDate = returnDate;
    }

    public BorrowerMgd getBorrower() {
        return borrower;
    }

    public BookMgd getBook() {
        return book;
    }

    public OffsetDateTime getBorrowDate() {
        return borrowDate;
    }

    public OffsetDateTime getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(OffsetDateTime returnDate) {
        this.returnDate = returnDate;
    }
}
