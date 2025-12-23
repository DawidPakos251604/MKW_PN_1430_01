package pl.library.repository.dao;

import com.datastax.oss.driver.api.core.PagingIterable;
import com.datastax.oss.driver.api.mapper.annotations.Delete;
import com.datastax.oss.driver.api.mapper.annotations.Insert;
import com.datastax.oss.driver.api.mapper.annotations.Select;
import com.datastax.oss.driver.api.mapper.annotations.StatementAttributes;

import java.util.UUID;

public interface LoansByBorrowerDao {

    @StatementAttributes(consistencyLevel = "QUORUM")
    @Insert
    void insert(LoansByBorrowerDao loan);

    @StatementAttributes(consistencyLevel = "QUORUM")
    @Select
    PagingIterable<LoansByBorrowerDao> findAllLoansOfBorrower(UUID borrowerUUID);

//    @StatementAttributes(consistencyLevel = "QUORUM")
//    @Select
//    LoansByBorrowerDao find(UUID borrowerUUID, UUID loanId);

    @StatementAttributes(consistencyLevel = "QUORUM")
    @Delete
    void delete(LoansByBorrowerDao loan);
}
