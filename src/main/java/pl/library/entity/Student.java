package pl.library.entity;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("STUDENT")
public class Student extends Borrower {
    int maxBorrows = 3;
}
