package pl.library.repository;

import com.datastax.oss.driver.api.core.CqlIdentifier;
import com.datastax.oss.driver.api.core.CqlSession;
import com.datastax.oss.driver.api.core.PagingIterable;
import com.datastax.oss.driver.api.core.cql.ResultSet;
import com.datastax.oss.driver.api.core.cql.Row;
import com.datastax.oss.driver.api.core.cql.SimpleStatement;
import com.datastax.oss.driver.api.core.metadata.schema.ClusteringOrder;
import com.datastax.oss.driver.api.core.type.DataTypes;
import com.datastax.oss.driver.api.querybuilder.QueryBuilder;
import com.datastax.oss.driver.api.querybuilder.SchemaBuilder;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import pl.library.consts.CassandraConsts;

import pl.library.entity.Borrower;
import pl.library.repository.dao.BorrowerDao;
import pl.library.repository.mapper.BorrowerMapper;
import pl.library.repository.mapper.BorrowerMapperBuilder;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class BorrowerRepository extends AbstractCassandraRepository {

    private final CqlSession session;
    protected static final Logger logger = LogManager.getLogger(BorrowerRepository.class);

    public BorrowerRepository() {
        this.session = AbstractCassandraRepository.getDatabase();
        createTables();
    }

    public BorrowerRepository(boolean dropAndCreate) {
        this.session = AbstractCassandraRepository.getDatabase();
        if (dropAndCreate) {
            createTables();
        }
    }

    private void createTables() {

        SimpleStatement dropTableBorrower = SchemaBuilder.dropTable(CassandraConsts.BORROWER_TABLE_NAME_CQL).ifExists().build();
        session.execute(dropTableBorrower);

        SimpleStatement createBorrowerTable = SchemaBuilder.createTable(CassandraConsts.BORROWER_TABLE_NAME_CQL)
                .ifNotExists()
                .withPartitionKey(CassandraConsts.BORROWER_ID_NAME_CQL, DataTypes.UUID)
                .withColumn(CassandraConsts.BORROWER_FIRSTNAME_NAME_CQL, DataTypes.TEXT)
                .withColumn(CassandraConsts.BORROWER_LASTNAME_NAME_CQL, DataTypes.TEXT)
                .withColumn(CassandraConsts.BORROWER_TYPE_NAME_CQL, DataTypes.TEXT)
                .build();

        session.execute(createBorrowerTable);
    }

    public void insertBorrower(Borrower borrower) {
        try {
            BorrowerMapper borrowerMapper = new BorrowerMapperBuilder(session).build();
            BorrowerDao borrowerDao = borrowerMapper.borrowerDao();
            borrowerDao.insert(borrower);
        } catch (Exception e) {
            logger.error(e);
        }
    }

    public void deleteBorrower(Borrower borrower) {
        try {
            BorrowerMapper borrowerMapper = new BorrowerMapperBuilder(session).build();
            BorrowerDao borrowerDao = borrowerMapper.borrowerDao();
            borrowerDao.delete(borrower);
        } catch (Exception e) {
            logger.error(e);
        }
    }

    public void updateBorrower(Borrower borrower) {
        try {
            BorrowerMapper borrowerMapper = new BorrowerMapperBuilder(session).build();
            BorrowerDao borrowerDao = borrowerMapper.borrowerDao();
            borrowerDao.update(borrower);
        } catch (Exception e) {
            logger.error(e);
        }
    }

    public Borrower findById(UUID borrowerId) {
        try {
            BorrowerMapper borrowerMapper = new BorrowerMapperBuilder(session).build();
            BorrowerDao borrowerDao = borrowerMapper.borrowerDao();
            return borrowerDao.findById(borrowerId);
        } catch (Exception e) {
            logger.error(e);
            return null;
        }
    }

    public List<Borrower> getAllBorrowers() {
        List<Borrower> result = new ArrayList<>();
        try {
            BorrowerMapper borrowerMapper = new BorrowerMapperBuilder(session).build();
            BorrowerDao borrowerDao = borrowerMapper.borrowerDao();
            PagingIterable<Borrower> borrowers = borrowerDao.getAllBorrowers();
            for (Borrower borrower : borrowers) {
                result.add(borrower);
            }
        } catch (Exception e) {
            logger.error(e);
        }
        return result;
    }

    public long count() {
        BorrowerMapper borrowerMapper = new BorrowerMapperBuilder(session).build();
        BorrowerDao borrowerDao = borrowerMapper.borrowerDao();
        return borrowerDao.count();
    }

}
