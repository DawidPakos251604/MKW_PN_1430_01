package pl.library.repository;

import pl.library.entity.BookMgd;
import java.util.List;

public interface BookRepository {
    void save(BookMgd book);
    BookMgd find(Long id);
    BookMgd findByTitle(String title);
    List<BookMgd> findAll();
    void add(BookMgd book);
}
