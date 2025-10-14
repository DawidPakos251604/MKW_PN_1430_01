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

    @Column(name = "BOOKBORROWDATE", nullable = false)
    private OffsetDateTime borrowDate;

    @Column(name = "BOOKRETURNDATE")
    private OffsetDateTime returnDate;

    public Loan() {}

    public Loan(Borrower borrower, Book book) {
        this.borrower = borrower;
        this.book = book;
        this.borrowDate = OffsetDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public Borrower getBorrower() {
        return borrower;
    }

    public Book getBook() {
        return book;
    }

    public OffsetDateTime getBorrowDate() {
        return borrowDate;
    }

    public OffsetDateTime getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(OffsetDateTime returnDate) {
        this.returnDate = returnDate;
    }
}
