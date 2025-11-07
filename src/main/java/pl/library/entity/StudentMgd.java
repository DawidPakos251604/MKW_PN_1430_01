package pl.library.entity;

import org.bson.codecs.pojo.annotations.BsonCreator;
import org.bson.codecs.pojo.annotations.BsonProperty;
import org.bson.types.ObjectId;

import java.util.List;

public class StudentMgd extends BorrowerMgd {

    private static final int MAX_BORROWS = 3;

    @BsonCreator
    public StudentMgd(
            @BsonProperty("_id") ObjectId id,
            @BsonProperty("firstname") String firstname,
            @BsonProperty("lastname") String lastname,
            @BsonProperty("borrowertype") Type borrowerType,
            @BsonProperty("loans") List<ObjectId> currentLoans
    ) {
        super(id, firstname, lastname, borrowerType, currentLoans);
    }

    public StudentMgd(String firstname, String lastname) {
        super(null, firstname, lastname, Type.STUDENT, null);
    }

    @Override
    public int getMaxBorrows() {
        return MAX_BORROWS;
    }
}
