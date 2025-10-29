package pl.library.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import pl.library.entity.BookMgd;
import java.util.List;

public class BookRepositoryImpl implements BookRepository {

    @PersistenceContext
    private EntityManager em;

    @Override
    @Transactional
    public void save(BookMgd book) {
        if (book.getId() == null) {
            em.persist(book);
        } else {
            em.merge(book);
        }
    }

    @Override
    public BookMgd find(Long id) {
        return em.find(BookMgd.class, id);
    }

    @Override
    public BookMgd findByTitle(String title) {
        return em.createQuery("SELECT b FROM Book b WHERE b.title = :title", BookMgd.class)
                .setParameter("title", title)
                .getSingleResult();
    }

    @Override
    public List<BookMgd> findAll() {
        return em.createQuery("SELECT b FROM Book b", BookMgd.class).getResultList();
    }

    @Override
    public void add(BookMgd book) {

    }
}
