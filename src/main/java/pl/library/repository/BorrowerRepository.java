package pl.library.repository;

import pl.library.entity.Borrower;
import java.util.List;

public interface BorrowerRepository {
    void save(Borrower borrower);
    Borrower find(Long id);
    Borrower findWithLock(Long id);
    List<Borrower> findAll();
}
