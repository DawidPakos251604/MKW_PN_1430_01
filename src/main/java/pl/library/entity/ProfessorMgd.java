package pl.library.entity;

import org.bson.codecs.pojo.annotations.BsonCreator;
import org.bson.codecs.pojo.annotations.BsonProperty;
import org.bson.types.ObjectId;

import java.util.List;

public class ProfessorMgd extends BorrowerMgd {

    private static final int MAX_BORROWS = 5;

    @BsonCreator
    public ProfessorMgd(
            @BsonProperty("_id") ObjectId id,
            @BsonProperty("firstname") String firstname,
            @BsonProperty("lastname") String lastname,
            @BsonProperty("borrowertype") Type borrowerType,
            @BsonProperty("loans") List<ObjectId> currentLoans
    ) {
        super(id, firstname, lastname, borrowerType, currentLoans);
    }

    public ProfessorMgd(String firstname, String lastname) {
        super(null, firstname, lastname, Type.PROFESSOR, null);
    }

    @Override
    public int getMaxBorrows() {
        return MAX_BORROWS;
    }
}
