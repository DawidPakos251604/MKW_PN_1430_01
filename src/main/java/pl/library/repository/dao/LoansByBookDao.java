package pl.library.repository.dao;

import com.datastax.oss.driver.api.core.PagingIterable;
import com.datastax.oss.driver.api.mapper.annotations.Delete;
import com.datastax.oss.driver.api.mapper.annotations.Insert;
import com.datastax.oss.driver.api.mapper.annotations.Select;
import com.datastax.oss.driver.api.mapper.annotations.StatementAttributes;

import java.util.UUID;

public interface LoansByBookDao {

    @StatementAttributes(consistencyLevel = "QUORUM")
    @Insert
    void insert(LoansByBookDao loan);

//    @StatementAttributes(consistencyLevel = "QUORUM")
//    @Select
//    LoansByBookDao find(UUID bookUUID, UUID borrowerUUID);

    @StatementAttributes(consistencyLevel = "QUORUM")
    @Delete
    void delete(LoansByBookDao loan);
}
