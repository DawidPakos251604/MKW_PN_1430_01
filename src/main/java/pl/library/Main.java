package pl.library;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import pl.library.entity.*;
import pl.library.repository.*;
import pl.library.service.LibraryService;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        // --- Tworzymy repozytoria i serwis ---
        BookRepositoryImpl bookRepo = new BookRepositoryImpl();
        BorrowerRepository borrowerRepo = new BorrowerRepositoryImpl();

        BorrowerMgd student = new StudentMgd("Anna", "Kowalska");
        BorrowerMgd professor = new ProfessorMgd("Jan", "Nowak");
        borrowerRepo.add(student);
        borrowerRepo.add(professor);

        LibraryService libraryService = new LibraryService(bookRepo, borrowerRepo);

        BookMgd book1 = new BookMgd( "Wiedźmin: Ostatnie życzenie", 1);
        BookMgd book2 = new BookMgd( "Dune", 1);
        bookRepo.add(book1);
        bookRepo.add(book2);
        System.out.println("Inserted book1 id: " + book1.getId());
        System.out.println("Found book1 id: " + bookRepo.findById(book1.getId()));

        System.out.println(" Dodano książki i czytelnika do bazy.");

        // --- Wypisz stan przed wypożyczeniem ---
        System.out.println("\n Książki w bazie:");
        for (BookMgd b : bookRepo.findAll()) {
            System.out.println("- " + b.getTitle() + " (available=" + b.getAvailable() + ")");
        }
        for (BookMgd b : bookRepo.findAll()) {
            System.out.println(b);
        }


        // --- Wypożycz książkę ---
        System.out.println("\n Próba wypożyczenia książki...");
        libraryService.borrowBook(student.getId(), book1.getId());
        System.out.println(" Książka wypożyczona!");

        // --- Wypisz stan po wypożyczeniu ---
        BorrowerMgd borrowerAfter = borrowerRepo.findById(student.getId());
        System.out.println("\n Czytelnik po wypożyczeniu:");
        System.out.println(borrowerAfter.getFirstname() + " ma wypożyczone: " + borrowerAfter.getCurrentLoans());

        // --- Zwróć książkę ---
        System.out.println("\n Zwrot książki...");
        libraryService.returnBook(student.getId(), book1.getId());
        System.out.println(" Książka zwrócona!");

        // --- Wypisz końcowy stan ---
        List<BookMgd> allBooks = bookRepo.findAll();
        System.out.println("\n Aktualny stan książek:");
        for (BookMgd b : allBooks) {
            System.out.println("- " + b.getTitle() + " (available=" + b.getAvailable() + ")");
        }

        System.out.println("\n Test zakończony pomyślnie.");

    }


}