package pl.library.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import pl.library.entity.LoanMgd;

import java.util.List;

public class LoanRepositoryImpl implements LoanRepository {

    @PersistenceContext
    private EntityManager em;

    @Override
    @Transactional
    public void save(LoanMgd loan) {
        if (loan.getId() == null) {
            em.persist(loan);
        } else {
            em.merge(loan);
        }
    }

    @Override
    public LoanMgd find(Long id) {
        return em.find(LoanMgd.class, id);
    }

    @Override
    public List<LoanMgd> findByBorrowerId(Long borrowerId) {
        return em.createQuery("SELECT l FROM Loan l WHERE l.borrower.id = :id", LoanMgd.class)
                .setParameter("id", borrowerId)
                .getResultList();
    }

    @Override
    public List<LoanMgd> findByBookId(Long bookId) {
        return em.createQuery("SELECT l FROM Loan l WHERE l.book.id = :id", LoanMgd.class)
                .setParameter("id", bookId)
                .getResultList();
    }
}
