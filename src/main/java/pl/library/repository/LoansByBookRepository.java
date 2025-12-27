package pl.library.repository;

import com.datastax.oss.driver.api.core.CqlSession;
import com.datastax.oss.driver.api.core.cql.SimpleStatement;
import com.datastax.oss.driver.api.core.type.DataTypes;
import com.datastax.oss.driver.api.querybuilder.SchemaBuilder;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import pl.library.consts.CassandraConsts;
import pl.library.entity.LoansByBook;
import pl.library.repository.dao.LoansByBookDao;
import pl.library.repository.mapper.LoansByBookMapper;
import pl.library.repository.mapper.LoansByBookMapperBuilder;

import java.util.UUID;

public class LoansByBookRepository extends AbstractCassandraRepository {

    private static final Logger logger = LogManager.getLogger(LoansByBookRepository.class);
    private final CqlSession session;

    public LoansByBookRepository() {
        this.session = AbstractCassandraRepository.getDatabase();
        createTables();
    }

    public LoansByBookRepository(boolean dropAndCreate) {
        this.session = AbstractCassandraRepository.getDatabase();
        if (dropAndCreate) createTables();
    }

    private void createTables() {

        SimpleStatement dropTableLoansByBook = SchemaBuilder.dropTable(CassandraConsts.LOANS_BY_BOOK_TABLE_NAME_CQL).ifExists().build();
        session.execute(dropTableLoansByBook);

        SimpleStatement createTable = SchemaBuilder.createTable(CassandraConsts.LOANS_BY_BOOK_TABLE_NAME_CQL)
                .ifNotExists()
                .withPartitionKey(CassandraConsts.LOAN_BY_BOOK_ID_NAME_CQL, DataTypes.UUID)
                .withClusteringColumn(CassandraConsts.LOAN_ID_NAME_CQL, DataTypes.UUID)
                .withColumn(CassandraConsts.LOAN_BY_BORROWER_ID_NAME_CQL, DataTypes.UUID)
                .build();

        session.execute(createTable);
    }

    public void insertLoan(LoansByBook loan) {
        try {
            LoansByBookMapper mapper = new LoansByBookMapperBuilder(session).build();
            LoansByBookDao dao = mapper.loansByBookDao();
            dao.insert(loan);
        } catch (Exception e) {
            logger.error(e);
        }
    }

    public void deleteLoan(LoansByBook loan) {
        try {
            LoansByBookMapper mapper = new LoansByBookMapperBuilder(session).build();
            LoansByBookDao dao = mapper.loansByBookDao();
            dao.delete(loan);
        } catch (Exception e) {
            logger.error(e);
        }
    }

    public LoansByBook findLoan(UUID bookId, UUID loanId) {
        try {
            LoansByBookMapper mapper = new LoansByBookMapperBuilder(session).build();
            LoansByBookDao dao = mapper.loansByBookDao();
            return dao.find(bookId, loanId);
        } catch (Exception e) {
            logger.error(e);
            return null;
        }
    }
}
