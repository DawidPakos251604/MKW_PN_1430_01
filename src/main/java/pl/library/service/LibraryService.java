package pl.library.service;

import pl.library.entity.*;
import pl.library.repository.*;

public class LibraryService {

    private final BookRepository bookRepository;
    private final BorrowerRepository borrowerRepository;

    public LibraryService(BookRepository bookRepository,
                          BorrowerRepository borrowerRepository) {
        this.bookRepository = bookRepository;
        this.borrowerRepository = borrowerRepository;
    }

    public void borrowBook() {

    }

    public void returnBook() {

    }
}
