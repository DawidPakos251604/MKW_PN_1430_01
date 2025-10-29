package pl.library.repository;

import pl.library.entity.BorrowerMgd;
import java.util.List;

public interface BorrowerRepository {
    void save(BorrowerMgd borrower);
    BorrowerMgd find(Long id);
    BorrowerMgd findWithLock(Long id);
    List<BorrowerMgd> findAll();
    void add(BorrowerMgd borrower);
}
