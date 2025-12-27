package pl.library.repository.dao;

import com.datastax.oss.driver.api.core.PagingIterable;
import com.datastax.oss.driver.api.mapper.annotations.*;
import pl.library.entity.LoansByBook;

import java.util.UUID;

@Dao
public interface LoansByBookDao {

    @StatementAttributes(consistencyLevel = "QUORUM")
    @Insert
    void insert(LoansByBook loan);

    @StatementAttributes(consistencyLevel = "QUORUM")
    @Select
    LoansByBook find(UUID bookUUID, UUID borrowerUUID);

    @StatementAttributes(consistencyLevel = "QUORUM")
    @Delete
    void delete(LoansByBook loan);
}
