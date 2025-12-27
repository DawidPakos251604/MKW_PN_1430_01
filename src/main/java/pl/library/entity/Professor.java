package pl.library.entity;

import java.util.UUID;

public class Professor extends BorrowerType {

    public Professor(
            UUID borrowerId,
            String firstname,
            String lastname
    ) {
        super(borrowerId, firstname, lastname, "professor", 5);
    }
}