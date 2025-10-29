package pl.library.entity;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import org.bson.codecs.pojo.annotations.BsonCreator;
import org.bson.codecs.pojo.annotations.BsonProperty;

import java.util.ArrayList;
import java.util.List;

public abstract class BorrowerMgd extends AbstractEntityMgd {

    @NotEmpty
    @BsonProperty("firstname")
    private String firstname;

    @NotEmpty
    @BsonProperty("lastname")
    private String lastname;

    @NotEmpty
    @BsonProperty("username")
    private String username;

    @NotEmpty
    @BsonProperty("password")
    private String password;

    @BsonProperty("loans")
    private List<LoanMgd> currentLoans = new ArrayList<>();

    @NotNull
    @BsonProperty("borrowertype")
    private Type borrowerType;

    public enum Type {
        STUDENT,
        PROFESSOR
    }

    @BsonCreator
    public BorrowerMgd(
            @BsonProperty("_id") UniqueIdMgd entityId,
            @BsonProperty("firstname") String firstname,
            @BsonProperty("lastname") String lastname,
            @BsonProperty("username") String username,
            @BsonProperty("password") String password,
            @BsonProperty("borrowertype") Type borrowerType,
            @BsonProperty("loans") List<LoanMgd> currentLoans
    ) {
        super(entityId);
        this.firstname = firstname;
        this.lastname = lastname;
        this.username = username;
        this.password = password;
        this.borrowerType = borrowerType;
        if (currentLoans != null)
            this.currentLoans = currentLoans;
    }

    public String getFirstname() {
        return firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public List<LoanMgd> getCurrentLoans() {
        return currentLoans;
    }

    public Type getBorrowerType() {
        return borrowerType;
    }

    public abstract int getMaxBorrows();
}
