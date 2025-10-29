package pl.library.entity;

import org.bson.codecs.pojo.annotations.BsonCreator;
import org.bson.codecs.pojo.annotations.BsonProperty;
import org.bson.types.ObjectId;

public class ProfessorMgd extends BorrowerMgd {

    private static final int MAX_BORROWS = 5;

    @BsonCreator
    public ProfessorMgd(
            @BsonProperty("_id") ObjectId entityId,
            @BsonProperty("firstname") String firstname,
            @BsonProperty("lastname") String lastname,
            @BsonProperty("username") String username,
            @BsonProperty("password") String password
    ) {
        super(entityId, firstname, lastname, Type.PROFESSOR, null);
    }

    @Override
    public int getMaxBorrows() {
        return MAX_BORROWS;
    }
}
