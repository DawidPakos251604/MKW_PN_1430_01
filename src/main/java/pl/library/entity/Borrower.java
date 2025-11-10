package pl.library.entity;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import org.bson.codecs.pojo.annotations.*;
import org.bson.types.ObjectId;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class Borrower extends AbstractEntity implements Serializable {

//    @BsonId
//    @BsonProperty("_id")
//    private ObjectId id;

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
    private BorrowerType borrowerType;

    public Borrower(String firstname, String lastname, BorrowerType borrowerType) {
        super(new ObjectId());
        this.firstname = firstname;
        this.lastname = lastname;
        this.borrowerType = borrowerType;
    }

    @BsonCreator
    public Borrower(
            @BsonProperty("_id") ObjectId id,
            @BsonProperty("firstname") String firstname,
            @BsonProperty("lastname") String lastname,
            @BsonProperty("borrowertype") BorrowerType borrowerType,
            @BsonProperty("loans") List<ObjectId> currentLoans
    ) {
        super(id = (id != null) ? id : new ObjectId());
        this.firstname = firstname;
        this.lastname = lastname;
        this.borrowerType = borrowerType;
        if (currentLoans != null)
            this.currentLoans = currentLoans;
    }

    @Override
    public boolean equals(Object obj) {
        return this.getId().equals(((Borrower) obj).getId())
                && this.firstname.equals(((Borrower) obj).firstname)
                && this.lastname.equals(((Borrower) obj).lastname)
                && this.getCurrentLoans() == ((Borrower) obj).getCurrentLoans()
                && this.getMaxBorrows() == ((Borrower) obj).getMaxBorrows();
    }

    //public ObjectId getId() {return id;}

    public String getFirstname() {
        return firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public List<ObjectId> getCurrentLoans() {
        return currentLoans;
    }

    public BorrowerType getBorrowerType() {
        return borrowerType;
    }

    @BsonIgnore
    public int getMaxBorrows() {
        return borrowerType.getMaxBorrows();
    }
}
