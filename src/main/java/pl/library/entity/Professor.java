package pl.library.entity;

import com.datastax.oss.driver.api.mapper.annotations.CqlName;
import com.datastax.oss.driver.api.mapper.annotations.Entity;
import com.datastax.oss.driver.api.mapper.annotations.PropertyStrategy;
import com.datastax.oss.driver.api.mapper.entity.naming.GetterStyle;

import java.util.UUID;

import pl.library.consts.CassandraConsts;

@Entity(defaultKeyspace = CassandraConsts.DEFAULT_NAMESPACE)
@CqlName(CassandraConsts.BORROWER_TABLE_NAME)
@PropertyStrategy(mutable = false, getterStyle = GetterStyle.JAVABEANS)
public class Professor extends BorrowerType {

    public Professor(
            UUID borrowerId,
            String firstname,
            String lastname
    ) {
        super(borrowerId, firstname, lastname, "professor", 5);
    }
}