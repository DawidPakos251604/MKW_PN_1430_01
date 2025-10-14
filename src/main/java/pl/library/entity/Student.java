package pl.library.entity;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("STUDENT")
public class Student extends Borrower {

    private static final int MAX_BORROWS = 3;

    public Student() {}

    public Student(String firstname, String lastname) {
        super(firstname, lastname);
    }

    @Override
    public int getMaxBorrows() {
        return MAX_BORROWS;
    }
}
