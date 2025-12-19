package pl.library.entity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Borrower implements Serializable {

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

    @Override
    public boolean equals(Object obj) {
        return this.getId().equals(((Borrower) obj).getId())
                && this.firstname.equals(((Borrower) obj).firstname)
                && this.lastname.equals(((Borrower) obj).lastname)
                && this.getCurrentLoans() == ((Borrower) obj).getCurrentLoans()
                && this.getMaxBorrows() == ((Borrower) obj).getMaxBorrows();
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
