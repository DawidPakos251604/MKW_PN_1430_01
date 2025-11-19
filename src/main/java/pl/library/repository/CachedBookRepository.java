package pl.library.repository;

import org.bson.types.ObjectId;
import pl.library.cache.CacheUtils;
import pl.library.entity.Book;

import java.time.Duration;
import java.util.List;

import com.mongodb.client.MongoClient;

public class CachedBookRepository implements BookRepository {

    private final BookRepository delegate;
    private final CacheUtils cacheUtils;
    private final Duration ttl;

    public CachedBookRepository(BookRepository delegate, CacheUtils cacheUtils, Duration ttl) {
        this.delegate = delegate;
        this.cacheUtils = cacheUtils;
        this.ttl = ttl;
    }

    @Override
    public void add(Book book) {
        delegate.add(book);
        invalidateCache(book.getId());
    }

    @Override
    public Book findById(ObjectId id) {
        String key = "book:" + id.toHexString();
        return cacheUtils.get(key, Book.class).orElseGet(() -> {
            Book book = delegate.findById(id);
            if (book != null) {
                cacheUtils.put(key, book, ttl);
            }
            return book;
        });
    }

    @Override
    public Book findByTitle(String title) {
        String key = "book:title:" + title;
        return cacheUtils.get(key, Book.class).orElseGet(() -> {
            Book book = delegate.findByTitle(title);
            if (book != null) {
                cacheUtils.put(key, book, ttl);
            }
            return book;
        });
    }

    @Override
    public List<Book> findAll() {
        return delegate.findAll();
    }

    @Override
    public boolean isAvailable(ObjectId id) {
        String key = "book:" + id.toHexString();
        Book book = cacheUtils.get(key, Book.class).orElse(null);
        if (book != null) {
            return book.isAvailable() == 1;
        }
        book = delegate.findById(id);
        if (book != null) {
            cacheUtils.put(key, book, ttl);
        }
        return delegate.isAvailable(id);
    }

    @Override
    public void delete(ObjectId id) {
        delegate.delete(id);
        invalidateCache(id);
    }

    @Override
    public void updateTitle(ObjectId id, String newTitle) {
        delegate.updateTitle(id, newTitle);
        invalidateCache(id);
    }

    @Override
    public void decreaseAvailable(ObjectId bookId) {
        delegate.decreaseAvailable(bookId);
        invalidateCache(bookId);
    }

    @Override
    public void increaseAvailable(ObjectId bookId) {
        delegate.increaseAvailable(bookId);
        invalidateCache(bookId);
    }

    @Override
    public MongoClient getMongoClient() {
        return delegate.getMongoClient();
    }

    public void invalidateCache(ObjectId id) {
        cacheUtils.invalidate("book:" + id.toHexString());
    }

    public void clearAllCache() {
        List<Book> books = delegate.findAll();
        for (Book book : books) {
            invalidateCache(book.getId());
        }
    }
}
