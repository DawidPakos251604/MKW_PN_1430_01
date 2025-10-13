package pl.library.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "borrower")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Borrower {
    @Id
    @Column(name = "BORROWER_ID")
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name = "FIRSTNAME")
    private String firstname;

    @Column(name = "LASTNAME")
    private String lastname;

    @OneToMany(mappedBy = "borrower")
    private List<Loan> currentLoans = new ArrayList<>();

}
