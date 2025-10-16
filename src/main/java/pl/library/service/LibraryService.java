package pl.library.service;

import jakarta.persistence.*;
import jakarta.transaction.Transactional;
import pl.library.entity.*;

import java.time.OffsetDateTime;

public class LibraryService {

    @PersistenceContext
    private EntityManager em;

    @Transactional
    public void borrowBook(Long borrowerId, Long bookId) {
        // Pobieranie z blokadą pesymistyczną
        Borrower borrower = em.find(Borrower.class, borrowerId, LockModeType.PESSIMISTIC_WRITE);
        Book book = em.find(Book.class, bookId, LockModeType.PESSIMISTIC_WRITE);

        // Sprawdzanie czy ksiazka jest dostepna
        if (!book.isAvailable()) {
            throw new IllegalStateException("Książka jest już wypożyczona przez kogoś innego!");
        }

        // Sprawdzanie limitu wypozyczen
        if (borrower.getCurrentLoans().size() >= borrower.getMaxBorrows()) {
            throw new IllegalStateException("Przekroczono limit wypożyczeń!");
        }

        // Tworzenie wypozyczenia
        Loan loan = new Loan(borrower, book);
        book.setAvailable(false);

        em.persist(loan);
        borrower.getCurrentLoans().add(loan);
        em.merge(book);
    }

    @Transactional
    public void returnBook(Long bookId) {
        Book book = em.find(Book.class, bookId, LockModeType.PESSIMISTIC_WRITE);
        Loan loan = em.createQuery(
                        "SELECT l FROM Loan l WHERE l.book.id = :bookId AND l.returnDate IS NULL", Loan.class)
                .setParameter("bookId", bookId)
                .setLockMode(LockModeType.PESSIMISTIC_WRITE)
                .getSingleResult();

        loan.setReturnDate(OffsetDateTime.now());
        book.setAvailable(true);

        em.merge(loan);
        em.merge(book);
    }
}
