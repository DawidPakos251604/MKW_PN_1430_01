package pl.library.repository.mapper;

import com.datastax.oss.driver.api.mapper.annotations.DaoFactory;
import com.datastax.oss.driver.api.mapper.annotations.DaoKeyspace;
import com.datastax.oss.driver.api.mapper.annotations.DaoTable;
import com.datastax.oss.driver.api.mapper.annotations.Mapper;
import pl.library.repository.dao.LoansByBorrowerDao;

@Mapper
public interface LoansByBorrowerMapper {

    @DaoFactory
    LoansByBorrowerDao loansByBorrowerDao(@DaoKeyspace String keyspace, @DaoTable String table);

    @DaoFactory
    LoansByBorrowerDao loansByBorrowerDao();
}
