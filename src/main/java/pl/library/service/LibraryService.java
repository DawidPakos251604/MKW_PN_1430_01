package pl.library.service;

import jakarta.persistence.OptimisticLockException;
import jakarta.transaction.Transactional;
import pl.library.entity.*;
import pl.library.repository.*;

import java.time.OffsetDateTime;
import java.util.List;

public class LibraryService {

    private final BookRepository bookRepository;
    private final BorrowerRepository borrowerRepository;
    private final LoanRepository loanRepository;

    public LibraryService(BookRepository bookRepository,
                          BorrowerRepository borrowerRepository,
                          LoanRepository loanRepository) {
        this.bookRepository = bookRepository;
        this.borrowerRepository = borrowerRepository;
        this.loanRepository = loanRepository;
    }

    @Transactional
    public void borrowBook(Long borrowerId, Long bookId) {
        BorrowerMgd borrower = borrowerRepository.findWithLock(borrowerId);
        BookMgd book = bookRepository.find(bookId);

        if (borrower == null || book == null) {
            throw new IllegalArgumentException("Nie znaleziono czytelnika lub książki!");
        }

        // Sprawdzanie dostępności książki
        if (!book.isAvailable()) {
            throw new IllegalStateException("Książka jest już wypożyczona przez kogoś innego!");
        }

        // Sprawdzanie limitu wypożyczeń
        List<LoanMgd> activeLoans = loanRepository.findByBorrowerId(borrowerId)
                .stream()
                .filter(l -> l.getReturnDate() == null)
                .toList();

        if (activeLoans.size() >= borrower.getMaxBorrows()) {
            throw new IllegalStateException("Przekroczono limit wypożyczeń!");
        }
 
        // Tworzenie wypożyczenia
        LoanMgd loan = new LoanMgd(borrower, book);
        book.setAvailable(false);

        try {
            loanRepository.save(loan);
            bookRepository.save(book);
        } catch (OptimisticLockException e) {
            throw new IllegalStateException("Książka została właśnie wypożyczona przez innego użytkownika. Spróbuj ponownie.");
        }
    }

    @Transactional
    public void returnBook(Long bookId) {
        BookMgd book = bookRepository.find(bookId);
        if (book == null) {
            throw new IllegalArgumentException("Nie znaleziono książki!");
        }

        List<LoanMgd> loans = loanRepository.findByBookId(bookId);
        LoanMgd activeLoan = loans.stream()
                .filter(l -> l.getReturnDate() == null)
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Książka nie jest obecnie wypożyczona!"));

        activeLoan.setReturnDate(OffsetDateTime.now());
        book.setAvailable(true);

        loanRepository.save(activeLoan);
        bookRepository.save(book);
    }
}
