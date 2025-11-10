package pl.library;

import pl.library.entity.*;
import pl.library.repository.*;
import pl.library.service.LibraryService;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        // --- Tworzymy repozytoria i serwis ---
        BookRepositoryImpl bookRepo = new BookRepositoryImpl();
        BorrowerRepository borrowerRepo = new BorrowerRepositoryImpl();

        BorrowerType student = new Student();
        BorrowerType professor = new Professor();

        Borrower borrower1 = new Borrower("Anna", "Kowalska", student);
        Borrower borrower2 = new Borrower("Jan", "Nowak", professor);

        borrowerRepo.add(borrower1);
        borrowerRepo.add(borrower2);

        LibraryService libraryService = new LibraryService(bookRepo, borrowerRepo);

        Book book1 = new Book("Wiedźmin: Ostatnie życzenie", 0);
        Book book2 = new Book("Dune", 1);
        bookRepo.add(book1);
        bookRepo.add(book2);
        System.out.println("Inserted book1 id: " + book1.getId());
        System.out.println("Found book1 id: " + bookRepo.findById(book1.getId()));

        System.out.println(" Dodano książki i czytelnika do bazy.");

        // --- Wypisz stan przed wypożyczeniem ---
        System.out.println("\n Książki w bazie:");
        for (Book b : bookRepo.findAll()) {
            System.out.println("- " + b.getTitle() + " (available=" + b.isAvailable() + ")");
        }

        // --- Wypożycz książkę ---
        System.out.println("\n Próba wypożyczenia książki...");
        libraryService.borrowBook(borrower1.getId(), book1.getId());
        System.out.println(" Książka wypożyczona!");

        // --- Wypisz stan po wypożyczeniu ---
        Borrower borrowerAfter = borrowerRepo.findById(borrower1.getId());
        System.out.println("\n Czytelnik po wypożyczeniu:");
        System.out.println(borrowerAfter.getFirstname() + " ma wypożyczone: " + borrowerAfter.getCurrentLoans());

        // --- Zwróć książkę ---
        System.out.println("\n Zwrot książki...");
        libraryService.returnBook(borrower1.getId(), book1.getId());
        System.out.println(" Książka zwrócona!");

        // --- Wypisz końcowy stan ---
        List<Book> allBooks = bookRepo.findAll();
        System.out.println("\n Aktualny stan książek:");
        for (Book b : allBooks) {
            System.out.println("- " + b.getTitle() + " (available=" + b.isAvailable() + ")");
        }

        System.out.println("\n Test zakończony pomyślnie.");

    }


}