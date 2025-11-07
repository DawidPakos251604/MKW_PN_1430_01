package pl.library.entity;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import org.bson.codecs.pojo.annotations.BsonCreator;
import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.codecs.pojo.annotations.BsonProperty;
import org.bson.types.ObjectId;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public abstract class BorrowerMgd  implements Serializable {

    @BsonId
    @BsonProperty("_id")
    private ObjectId id;

    @NotEmpty
    @BsonProperty("firstname")
    private String firstname;

    @NotEmpty
    @BsonProperty("lastname")
    private String lastname;

    @BsonProperty("loans")
    private List<ObjectId> currentLoans = new ArrayList<>();

    @NotNull
    @BsonProperty("borrowertype")
    private Type borrowerType;

    public enum Type {
        STUDENT,
        PROFESSOR
    }

    @BsonCreator
    public BorrowerMgd(
            @BsonProperty("_id") ObjectId id,
            @BsonProperty("firstname") String firstname,
            @BsonProperty("lastname") String lastname,
            @BsonProperty("borrowertype") Type borrowerType,
            @BsonProperty("loans") List<ObjectId> currentLoans
    ) {
        this.id = (id != null) ? id : new ObjectId();
        this.firstname = firstname;
        this.lastname = lastname;
        this.borrowerType = borrowerType;
        if (currentLoans != null)
            this.currentLoans = currentLoans;
    }

    public ObjectId getId() {return id;}

    public String getFirstname() {
        return firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public List<ObjectId> getCurrentLoans() {
        return currentLoans;
    }

    public Type getBorrowerType() {
        return borrowerType;
    }

    public abstract int getMaxBorrows();
}
