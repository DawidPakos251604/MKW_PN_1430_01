package pl.library.entity;

import java.util.UUID;

public class Student extends BorrowerType {

    public Student(
            UUID borrowerId,
            String firstname,
            String lastname
    ) {
        super(borrowerId, firstname, lastname, "student", 3);
    }
}