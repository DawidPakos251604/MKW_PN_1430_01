package pl.library.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "student")
public class Student extends Borrower {
}
