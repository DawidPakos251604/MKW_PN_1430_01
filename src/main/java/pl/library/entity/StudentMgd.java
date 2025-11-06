package pl.library.entity;

import org.bson.codecs.pojo.annotations.BsonCreator;
import org.bson.codecs.pojo.annotations.BsonProperty;
import org.bson.types.ObjectId;

public class StudentMgd extends BorrowerMgd {

    private static final int MAX_BORROWS = 3;

    @BsonCreator
    public StudentMgd(
            @BsonProperty("_id") ObjectId entityId,
            @BsonProperty("firstname") String firstname,
            @BsonProperty("lastname") String lastname,
            @BsonProperty("borrowertype") Type borrowerType,
            @BsonProperty("loans") java.util.List<ObjectId> currentLoans
    ) {
        super(null, firstname, lastname, borrowerType, currentLoans);
    }

    // Konstruktor ułatwiający tworzenie nowych obiektów (np. w kodzie)
    public StudentMgd(String firstname, String lastname) {
        super(null, firstname, lastname, Type.STUDENT, null);
    }

    @Override
    public int getMaxBorrows() {
        return MAX_BORROWS;
    }
}
