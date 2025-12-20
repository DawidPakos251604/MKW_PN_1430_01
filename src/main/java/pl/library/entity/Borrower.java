package pl.library.entity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Borrower {

    private Long id;

    private String firstname;

    private String lastname;

    private List<Object> currentLoans = new ArrayList<>();

    private BorrowerType borrowerType;

    public Borrower(String firstname, String lastname, BorrowerType borrowerType) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.borrowerType = borrowerType;
    }

    public Long getId() {
        return id;
    }

    public String getFirstname() {
        return firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public List<Object> getCurrentLoans() {
        return currentLoans;
    }

    public BorrowerType getBorrowerType() {
        return borrowerType;
    }

    public int getMaxBorrows() {
        return borrowerType.getMaxBorrows();
    }
}
