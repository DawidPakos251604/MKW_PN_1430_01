package pl.library.service;

import org.bson.types.ObjectId;
import pl.library.entity.*;
import pl.library.repository.*;

import java.time.OffsetDateTime;
import java.util.List;

public class LibraryService {

    private final BookRepository bookRepository;
    private final BorrowerRepository borrowerRepository;

    public LibraryService(BookRepository bookRepository,
                          BorrowerRepository borrowerRepository) {
        this.bookRepository = bookRepository;
        this.borrowerRepository = borrowerRepository;
    }

    public void borrowBook(ObjectId borrowerId, ObjectId bookId) {
        BorrowerMgd borrower = borrowerRepository.findById(borrowerId);
        BookMgd book = bookRepository.findById(bookId);

        if (borrower == null || book == null) {
            throw new IllegalArgumentException("Nie znaleziono czytelnika lub książki!");
        }

        // Sprawdzanie dostępności książki
        if (book.isAvailable() == 1) {
            throw new IllegalStateException("Książka jest już wypożyczona przez kogoś innego!");
        }


        if (borrower.getCurrentLoans().size() >= borrower.getMaxBorrows()) {
            throw new IllegalStateException("Przekroczono limit wypożyczeń!");
        }

        //dopisać wypożyczenie
    }

    public void returnBook(Long bookId) {
        //dopisać zwrot
    }
}
