package pl.library.repository;

import pl.library.entity.Loan;
import java.util.List;

public interface LoanRepository {
    void save(Loan loan);
    Loan find(Long id);
    List<Loan> findByBorrowerId(Long borrowerId);
    List<Loan> findByBookId(Long bookId);
}
