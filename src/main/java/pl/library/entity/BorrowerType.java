package pl.library.entity;

import com.datastax.oss.driver.api.mapper.annotations.CqlName;
import pl.library.consts.CassandraConsts;

import java.util.UUID;

public abstract class BorrowerType extends Borrower {

    @CqlName(CassandraConsts.BORROWER_TYPE_MAX_BORROWS_NAME)
    private final int maxBooks;

    protected BorrowerType(
            UUID borrowerId,
            String firstname,
            String lastname,
            String discriminator,
            int maxBooks
    ) {
        super(borrowerId, firstname, lastname, discriminator);
        this.maxBooks = maxBooks;
    }

    public int getMaxBooks() {
        return maxBooks;
    }
}