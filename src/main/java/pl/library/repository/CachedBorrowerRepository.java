package pl.library.repository;

import org.bson.types.ObjectId;
import pl.library.cache.CacheUtils;
import pl.library.entity.Borrower;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

public class CachedBorrowerRepository implements BorrowerRepository {

    private final BorrowerRepository delegate;
    private final CacheUtils cacheUtils;
    private final Duration ttl;

    public CachedBorrowerRepository(BorrowerRepository delegate, CacheUtils cacheUtils, Duration ttl) {
        this.delegate = delegate;
        this.cacheUtils = cacheUtils;
        this.ttl = ttl;
    }

    @Override
    public void add(Borrower borrower) {
        delegate.add(borrower);
        invalidateCache(borrower.getId());
    }

    @Override
    public Borrower findById(ObjectId id) {
        String key = "borrower:" + id.toHexString();
        return cacheUtils.get(key, Borrower.class).orElseGet(() -> {
            Borrower borrower = delegate.findById(id);
            if (borrower != null) {
                cacheUtils.put(key, borrower, ttl);
            }
            return borrower;
        });
    }

    @Override
    public List<Borrower> findAll() {
        return delegate.findAll();
    }

    @Override
    public boolean hasBook(ObjectId id, ObjectId bookId) {
        String key = "borrower:" + id.toHexString();
        Borrower borrower = cacheUtils.get(key, Borrower.class).orElse(null);
        if (borrower != null) {
            if(Arrays.asList(borrower.getCurrentLoans()).contains(bookId)) {
                return true;
            }
            return false;
        }
        borrower = delegate.findById(id);
        if (borrower != null) {
            cacheUtils.put(key, borrower, ttl);
        }
        return delegate.hasBook(id, bookId);
    }

    @Override
    public void delete(ObjectId id) {
        delegate.delete(id);
        invalidateCache(id);
    }

    @Override
    public void updateLastName(ObjectId id, String lastName) {
        delegate.updateLastName(id, lastName);
        invalidateCache(id);
    }

    @Override
    public void addBorrowedBook(ObjectId borrowerId, ObjectId bookId) {
        delegate.addBorrowedBook(borrowerId, bookId);
        invalidateCache(borrowerId);
    }

    @Override
    public void removeBorrowedBook(ObjectId borrowerId, ObjectId bookId) {
        delegate.removeBorrowedBook(borrowerId, bookId);
        invalidateCache(borrowerId);
    }

    public void invalidateCache(ObjectId id) {
        cacheUtils.invalidate("borrower:" + id.toHexString());
    }

    public void clearAllCache() {
        List<Borrower> borrowers = delegate.findAll();
        for (Borrower borrower : borrowers) {
            invalidateCache(borrower.getId());
        }
    }
}
