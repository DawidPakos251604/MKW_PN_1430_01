package pl.library.entity;

import com.datastax.oss.driver.api.mapper.annotations.CqlName;
import com.datastax.oss.driver.api.mapper.annotations.Entity;
import com.datastax.oss.driver.api.mapper.annotations.PartitionKey;
import com.datastax.oss.driver.api.mapper.annotations.PropertyStrategy;
import com.datastax.oss.driver.api.mapper.entity.naming.GetterStyle;
import java.util.UUID;

import pl.library.consts.CassandraConsts;

@Entity(defaultKeyspace = CassandraConsts.DEFAULT_NAMESPACE)
@CqlName(CassandraConsts.BORROWER_TABLE_NAME)
@PropertyStrategy(mutable = false, getterStyle = GetterStyle.JAVABEANS)
public class Borrower {

    @PartitionKey
    @CqlName(CassandraConsts.BORROWER_ID_NAME)
    private UUID borrowerId;

    @CqlName(CassandraConsts.BORROWER_FIRSTNAME_NAME)
    private String firstname;

    @CqlName(CassandraConsts.BORROWER_LASTNAME_NAME)
    private String lastname;

    @CqlName(CassandraConsts.BORROWER_TYPE_NAME)
    private String discriminator;

    public Borrower() {}

    public Borrower(UUID borrowerId, String firstname, String lastname, String discriminator) {
        this.borrowerId = borrowerId;
        this.firstname = firstname;
        this.lastname = lastname;
        this.discriminator = discriminator;
    }

    public UUID getBorrowerId() {
        return borrowerId;
    }

    public String getFirstname() {
        return firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public String getDiscriminator() {
        return discriminator;
    }
}