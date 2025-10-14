package pl.library.entity;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("PROFESSOR")
public class Professor extends Borrower {
    int maxBorrows = 5;
}
