package pl.library;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import pl.library.cache.CacheUtils;
import pl.library.cache.RedisClientProvider;
import pl.library.entity.*;
import pl.library.repository.*;
import pl.library.service.LibraryService;

import java.time.Duration;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        RedisClientProvider redisProvider = new RedisClientProvider("redis.properties");
        CacheUtils cacheUtils = new CacheUtils(redisProvider.getPool());
        Duration ttl = Duration.ofMinutes(5);

        BookRepositoryImpl bookRepo = new BookRepositoryImpl();
        BorrowerRepository borrowerRepo = new BorrowerRepositoryImpl();

        BookRepository cachedBookRepo =
                new CachedBookRepository(bookRepo, cacheUtils, ttl);

        BorrowerRepository cachedBorrowerRepo =
                new CachedBorrowerRepository(borrowerRepo, cacheUtils, ttl);

        // --- Serwis ---
        LibraryService libraryService = new LibraryService(bookRepo, borrowerRepo);

        // --- Dodaj czytelników ---
        BorrowerType student = new Student();
        BorrowerType professor = new Professor();

        Borrower borrower1 = new Borrower("Anna", "Kowalska", student);
        Borrower borrower2 = new Borrower("Jan", "Nowak", professor);

        borrowerRepo.add(borrower1);
        borrowerRepo.add(borrower2);

        // --- Dodaj książki ---
        Book book1 = new Book("Wiedźmin: Ostatnie życzenie", 0);
        Book book2 = new Book("Dune", 1);
        bookRepo.add(book1);
        bookRepo.add(book2);

        System.out.println("\n--- SPRAWDZANIE CACHE (Redis) ---");

        // --- Pierwsze odczytanie -> MongoDB ---
        long start1 = System.nanoTime();
        Book b1 = bookRepo.findById(book1.getId());
        long end1 = System.nanoTime();
        System.out.println("Pierwsze findById (Mongo): " + (end1 - start1) / 1_000_000 + " ms");

        // --- Drugie odczytanie -> Redis Cache ---
        long start2 = System.nanoTime();
        Book b2 = bookRepo.findById(book1.getId());
        long end2 = System.nanoTime();
        System.out.println("Drugie findById (Redis cache): " + (end2 - start2) / 1_000_000 + " ms");

        System.out.println("\n--- TEST LOGIKI BIBLIOTEKI ---");

        // --- Stan przed wypożyczeniem ---
        System.out.println("\nKsiążki:");
        for (Book b : bookRepo.findAll()) {
            System.out.println("- " + b.getTitle() + " (available=" + b.isAvailable() + ")");
        }

        // --- Wypożyczenie ---
        System.out.println("\nWypożyczanie książki...");
        libraryService.borrowBook(borrower1.getId(), book1.getId());
        System.out.println("Wypożyczono!");

        // --- Stan po wypożyczeniu ---
        Borrower borrowerAfter = borrowerRepo.findById(borrower1.getId());
        System.out.println("\nCzytelnik ma wypożyczone: " + borrowerAfter.getCurrentLoans());

        // --- Zwrot ---
        System.out.println("\nZwracanie książki...");
        libraryService.returnBook(borrower1.getId(), book1.getId());
        System.out.println("Zwrócono!");

        // --- Końcowy stan ---
        System.out.println("\nAktualny stan książek:");
        List<Book> allBooks = bookRepo.findAll();
        for (Book b : allBooks) {
            System.out.println("- " + b.getTitle() + " (available=" + b.isAvailable() + ")");
        }

        System.out.println("\n--- TEST ZAKOŃCZONY ---");
    }
}
