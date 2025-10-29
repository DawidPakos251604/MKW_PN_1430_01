package pl.library.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.LockModeType;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import pl.library.entity.BorrowerMgd;
import java.util.List;

public class BorrowerRepositoryImpl implements BorrowerRepository {

    @PersistenceContext
    private EntityManager em;

    @Override
    @Transactional
    public void save(BorrowerMgd borrower) {
        if (borrower.getId() == null) {
            em.persist(borrower);
        } else {
            em.merge(borrower);
        }
    }

    @Override
    public BorrowerMgd find(Long id) {
        return em.find(BorrowerMgd.class, id);
    }

    @Override
    public BorrowerMgd findWithLock(Long id) {
        return em.find(BorrowerMgd.class, id, LockModeType.PESSIMISTIC_WRITE);
    }

    @Override
    public List<BorrowerMgd> findAll() {
        return em.createQuery("SELECT b FROM Borrower b", BorrowerMgd.class).getResultList();
    }

    @Override
    public void add(BorrowerMgd borrower) {

    }
}
