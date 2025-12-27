package pl.library.repository.dao;

import com.datastax.oss.driver.api.core.PagingIterable;
import com.datastax.oss.driver.api.mapper.annotations.*;
import pl.library.entity.LoansByBorrower;

import java.util.UUID;

@Dao
public interface LoansByBorrowerDao {

    @StatementAttributes(consistencyLevel = "QUORUM")
    @Insert
    void insert(LoansByBorrower loan);

    @StatementAttributes(consistencyLevel = "QUORUM")
    @Select
    PagingIterable<LoansByBorrower> findAllLoansOfBorrower(UUID borrowerUUID);

    @StatementAttributes(consistencyLevel = "QUORUM")
    @Select
    LoansByBorrower find(UUID borrowerUUID, UUID loanId);

    @StatementAttributes(consistencyLevel = "QUORUM")
    @Delete
    void delete(LoansByBorrower loan);
}
