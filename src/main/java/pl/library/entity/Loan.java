package pl.library.entity;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.bson.types.ObjectId;

@Getter
@Setter
@NoArgsConstructor
public class Loan {
    private ObjectId loanId;
    private ObjectId bookId;
    private ObjectId borrowerId;
    private String libraryName;

    public Loan(ObjectId bookId, ObjectId borrowerId, String libraryName) {
        this.loanId = new ObjectId();
        this.bookId = bookId;
        this.borrowerId = borrowerId;
        this.libraryName = libraryName;
    }

    public ObjectId getLoanId() {
        return loanId;
    }

    public ObjectId getBookId() {
        return bookId;
    }

    public ObjectId getBorrowerId() {
        return borrowerId;
    }

    public String getLibraryName() {
        return libraryName;
    }

}
