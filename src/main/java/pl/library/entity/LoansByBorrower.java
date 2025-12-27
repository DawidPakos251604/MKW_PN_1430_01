package pl.library.entity;

import com.datastax.oss.driver.api.mapper.annotations.*;
import com.datastax.oss.driver.api.mapper.entity.naming.GetterStyle;
import pl.library.consts.CassandraConsts;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Entity(defaultKeyspace = CassandraConsts.DEFAULT_NAMESPACE)
@CqlName(CassandraConsts.LOANS_BY_BORROWER_TABLE_NAME)
@PropertyStrategy(mutable = false, getterStyle = GetterStyle.JAVABEANS)
public class LoansByBorrower {

    @CqlName(CassandraConsts.BORROWER_ID_NAME)
    @PartitionKey
    private UUID borrowerUUID;

    @ClusteringColumn
    @CqlName(CassandraConsts.LOAN_BY_BORROWER_ID_NAME)
    private UUID id;

    @CqlName(CassandraConsts.LOAN_BY_BORROWER_BOOKS_NAME)
    private List<Map<String, UUID>> booksUUID = new ArrayList<>();

    public LoansByBorrower(UUID borrowerUUID, UUID id, List<Map<String, UUID>> booksUUID) {
        this.borrowerUUID = borrowerUUID;
        this.id = id;
        this.booksUUID = booksUUID;
    }

    public UUID getBorrowerUUID() {
        return borrowerUUID;
    }

    public UUID getId() {
        return id;
    }

    public List<Map<String, UUID>> getBooksUUID() {
        return booksUUID;
    }
}
