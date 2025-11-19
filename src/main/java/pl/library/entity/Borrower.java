package pl.library.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import org.bson.codecs.pojo.annotations.*;
import org.bson.types.ObjectId;
import pl.library.Serializer.ObjectIdDeserializer;
import pl.library.Serializer.ObjectIdSerializer;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class Borrower extends AbstractEntity implements Serializable {

    @NotEmpty
    @BsonProperty("firstname")
    private String firstname;

    @NotEmpty
    @BsonProperty("lastname")
    private String lastname;

    @JsonSerialize(contentUsing = ObjectIdSerializer.class)
    @JsonDeserialize(contentUsing = ObjectIdDeserializer.class)
    @BsonProperty("loans")
    private List<ObjectId> currentLoans = new ArrayList<>();

    @NotNull
    @BsonProperty("borrowertype")
    @JsonTypeInfo(
            use = JsonTypeInfo.Id.NAME,
            include = JsonTypeInfo.As.PROPERTY,
            property = "type"
    )
    @JsonSubTypes({
            @JsonSubTypes.Type(value = Professor.class, name = "PROFESSOR"),
            @JsonSubTypes.Type(value = Student.class, name = "STUDENT")
    })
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

    @JsonIgnore
    @BsonIgnore
    public int getMaxBorrows() {
        return borrowerType.getMaxBorrows();
    }
}
