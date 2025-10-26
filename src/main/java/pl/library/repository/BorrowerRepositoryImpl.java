package pl.library.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.LockModeType;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import pl.library.entity.Borrower;
import java.util.List;

public class BorrowerRepositoryImpl implements BorrowerRepository {

    @PersistenceContext
    private EntityManager em;

    @Override
    @Transactional
    public void save(Borrower borrower) {
        if (borrower.getId() == null) {
            em.persist(borrower);
        } else {
            em.merge(borrower);
        }
    }

    @Override
    public Borrower find(Long id) {
        return em.find(Borrower.class, id);
    }

    @Override
    public Borrower findWithLock(Long id) {
        return em.find(Borrower.class, id, LockModeType.PESSIMISTIC_WRITE);
    }

    @Override
    public List<Borrower> findAll() {
        return em.createQuery("SELECT b FROM Borrower b", Borrower.class).getResultList();
    }
}
