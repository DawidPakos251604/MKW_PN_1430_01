package pl.library.repository;

import pl.library.entity.Book;
import java.util.List;

public interface BookRepository {
    void save(Book book);
    Book find(Long id);
    Book findByTitle(String title);
    List<Book> findAll();
}
