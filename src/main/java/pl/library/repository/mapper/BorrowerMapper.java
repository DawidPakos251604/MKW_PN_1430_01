package pl.library.repository.mapper;

import com.datastax.oss.driver.api.mapper.annotations.DaoFactory;
import com.datastax.oss.driver.api.mapper.annotations.DaoKeyspace;
import com.datastax.oss.driver.api.mapper.annotations.DaoTable;
import com.datastax.oss.driver.api.mapper.annotations.Mapper;
import pl.library.repository.dao.BorrowerDao;

@Mapper
public interface BorrowerMapper {

    @DaoFactory
    BorrowerDao borrowerDao(@DaoKeyspace String keyspace, @DaoTable String table);

    @DaoFactory
    BorrowerDao borrowerDao();
}
