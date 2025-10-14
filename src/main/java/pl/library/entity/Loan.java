package pl.library.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.time.OffsetDateTime;

@Entity
@Table(name = "loan")
public class Loan {
    @Id
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "BORROWER_ID")
    @NotNull
    private Borrower borrower;

    @ManyToOne
    @JoinColumn(name = "BOOK_ID")
    @NotNull
    private Book book;

    @Column(name = "BOOKBORROWDATE")
    private OffsetDateTime borrowDate;

    @Column(name = "BOOKRETURNDATE")
    private OffsetDateTime returnDate = null;

}
