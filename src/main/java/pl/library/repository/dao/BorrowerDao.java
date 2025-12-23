package pl.library.repository.dao;

import com.datastax.oss.driver.api.core.PagingIterable;
import com.datastax.oss.driver.api.mapper.annotations.*;
import pl.library.consts.CassandraConsts;
import pl.library.entity.Borrower;

import java.util.UUID;

@Dao
public interface BorrowerDao {

    @StatementAttributes(consistencyLevel = "QUORUM")
    @Insert
    void insert(Borrower borrower);

    @StatementAttributes(consistencyLevel = "QUORUM")
    @Select/*("SELECT * FROM " + CassandraConsts.BORROWER_TABLE_NAME)*/
    PagingIterable<Borrower> getAllBorrowers();

    @StatementAttributes(consistencyLevel = "QUORUM")
    @Select
    Borrower findById(UUID id);

    @StatementAttributes(consistencyLevel = "QUORUM")
    @Delete
    void delete(Borrower borrower);

    @StatementAttributes(consistencyLevel = "QUORUM")
    @Update
    void update(Borrower borrower);

    @StatementAttributes(consistencyLevel = "QUORUM")
    @Query("SELECT COUNT(*) FROM " + CassandraConsts.BORROWER_TABLE_NAME)
    long count();
}
