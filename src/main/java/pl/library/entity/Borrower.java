package pl.library.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "borrower")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "BORROWER_TYPE", discriminatorType = DiscriminatorType.STRING)
public abstract class Borrower {
    @Id
    @Column(name = "BORROWER_ID")
    @GeneratedValue(strategy = GenerationType.AUTO)
    @NotNull
    private Long id;

    @NotEmpty
    @Column(name = "FIRSTNAME")
    private String firstname;

    @NotEmpty
    @Column(name = "LASTNAME")
    private String lastname;

    @OneToMany(mappedBy = "borrower")
    private List<Loan> currentLoans = new ArrayList<>();

}
