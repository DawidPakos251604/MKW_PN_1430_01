package pl.library.entity;

import com.datastax.oss.driver.api.mapper.annotations.*;
import com.datastax.oss.driver.api.mapper.entity.naming.GetterStyle;
import pl.library.consts.CassandraConsts;

import java.util.UUID;

@Entity(defaultKeyspace = CassandraConsts.DEFAULT_NAMESPACE)
@CqlName(CassandraConsts.LOANS_BY_BOOK_TABLE_NAME)
@PropertyStrategy(mutable = false, getterStyle = GetterStyle.JAVABEANS)
public class LoansByBook {

    @PartitionKey
    @CqlName(CassandraConsts.LOAN_BY_BOOK_ID_NAME)
    private UUID bookId;

    @ClusteringColumn
    @CqlName(CassandraConsts.LOAN_ID_NAME)
    private UUID loanId;

    @CqlName(CassandraConsts.LOAN_BY_BORROWER_ID_NAME)
    private UUID borrowerId;

    public LoansByBook(UUID bookId, UUID loanId, UUID borrowerId) {
        this.bookId = bookId;
        this.loanId = loanId;
        this.borrowerId = borrowerId;
    }

    public UUID getBookId() {
        return bookId;
    }

    public UUID getLoanId() {
        return loanId;
    }

    public UUID getBorrowerId() {
        return borrowerId;
    }
}
