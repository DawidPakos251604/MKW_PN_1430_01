package pl.library.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import pl.library.entity.Loan;

import java.util.List;

public class LoanRepositoryImpl implements LoanRepository {

    @PersistenceContext
    private EntityManager em;

    @Override
    @Transactional
    public void save(Loan loan) {
        if (loan.getId() == null) {
            em.persist(loan);
        } else {
            em.merge(loan);
        }
    }

    @Override
    public Loan find(Long id) {
        return em.find(Loan.class, id);
    }

    @Override
    public List<Loan> findByBorrowerId(Long borrowerId) {
        return em.createQuery("SELECT l FROM Loan l WHERE l.borrower.id = :id", Loan.class)
                .setParameter("id", borrowerId)
                .getResultList();
    }

    @Override
    public List<Loan> findByBookId(Long bookId) {
        return em.createQuery("SELECT l FROM Loan l WHERE l.book.id = :id", Loan.class)
                .setParameter("id", bookId)
                .getResultList();
    }
}
