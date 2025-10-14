package pl.library.entity;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("PROFESSOR")
public class Professor extends Borrower {

    private static final int MAX_BORROWS = 5;

    public Professor() {}

    public Professor(String firstname, String lastname) {
        super(firstname, lastname);
    }

    @Override
    public int getMaxBorrows() {
        return MAX_BORROWS;
    }
}
