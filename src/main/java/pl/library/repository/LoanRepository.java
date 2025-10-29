package pl.library.repository;

import pl.library.entity.LoanMgd;
import java.util.List;

public interface LoanRepository {
    void save(LoanMgd loan);
    LoanMgd find(Long id);
    List<LoanMgd> findByBorrowerId(Long borrowerId);
    List<LoanMgd> findByBookId(Long bookId);
}
