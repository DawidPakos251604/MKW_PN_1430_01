package pl.library.repository;

import com.datastax.oss.driver.api.core.CqlSession;
import com.datastax.oss.driver.api.core.cql.SimpleStatement;
import com.datastax.oss.driver.api.core.type.DataTypes;
import com.datastax.oss.driver.api.querybuilder.SchemaBuilder;
import com.datastax.oss.driver.api.core.PagingIterable;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import pl.library.consts.CassandraConsts;
import pl.library.entity.LoansByBorrower;
import pl.library.repository.dao.LoansByBorrowerDao;
import pl.library.repository.mapper.LoansByBorrowerMapper;
import pl.library.repository.mapper.LoansByBorrowerMapperBuilder;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class LoansByBorrowerRepository extends AbstractCassandraRepository {

    private static final Logger logger = LogManager.getLogger(LoansByBorrowerRepository.class);
    private final CqlSession session;

    public LoansByBorrowerRepository() {
        this.session = AbstractCassandraRepository.getDatabase();
        createTables();
    }

    public LoansByBorrowerRepository(boolean dropAndCreate) {
        this.session = AbstractCassandraRepository.getDatabase();
        if (dropAndCreate) createTables();
    }

    private void createTables() {

        SimpleStatement dropTableLoansByBorrower = SchemaBuilder.dropTable(CassandraConsts.LOANS_BY_BORROWER_TABLE_NAME_CQL).ifExists().build();
        session.execute(dropTableLoansByBorrower);

        SimpleStatement createTable = SchemaBuilder.createTable(CassandraConsts.LOANS_BY_BORROWER_TABLE_NAME_CQL)
                .ifNotExists()
                .withPartitionKey(CassandraConsts.BORROWER_ID_NAME_CQL, DataTypes.UUID)
                .withClusteringColumn(CassandraConsts.LOAN_BY_BORROWER_ID_NAME_CQL, DataTypes.UUID)
                .withColumn(CassandraConsts.LOAN_BY_BORROWER_BOOKS_NAME_CQL, DataTypes.frozenListOf(DataTypes.frozenMapOf(DataTypes.TEXT, DataTypes.UUID)))
                .build();

        session.execute(createTable);
    }

    public void insertLoan(LoansByBorrower loan) {
        try {
            LoansByBorrowerMapper mapper = new LoansByBorrowerMapperBuilder(session).build();
            LoansByBorrowerDao dao = mapper.loansByBorrowerDao();
            dao.insert(loan);
        } catch (Exception e) {
            logger.error(e);
        }
    }

    public void deleteLoan(LoansByBorrower loan) {
        try {
            LoansByBorrowerMapper mapper = new LoansByBorrowerMapperBuilder(session).build();
            LoansByBorrowerDao dao = mapper.loansByBorrowerDao();
            dao.delete(loan);
        } catch (Exception e) {
            logger.error(e);
        }
    }

    public LoansByBorrower findLoan(UUID borrowerUUID, UUID loanId) {
        try {
            LoansByBorrowerMapper mapper = new LoansByBorrowerMapperBuilder(session).build();
            LoansByBorrowerDao dao = mapper.loansByBorrowerDao();
            return dao.find(borrowerUUID, loanId);
        } catch (Exception e) {
            logger.error(e);
            return null;
        }
    }

    public List<LoansByBorrower> findAllLoans(UUID borrowerUUID) {
        List<LoansByBorrower> result = new ArrayList<>();
        try {
            LoansByBorrowerMapper mapper = new LoansByBorrowerMapperBuilder(session).build();
            LoansByBorrowerDao dao = mapper.loansByBorrowerDao();
            PagingIterable<LoansByBorrower> loans = dao.findAllLoansOfBorrower(borrowerUUID);
            for (LoansByBorrower loan : loans) result.add(loan);
        } catch (Exception e) {
            logger.error(e);
        }
        return result;
    }
}
