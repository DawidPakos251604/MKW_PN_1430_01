package pl.library;

import jakarta.persistence.*;
import pl.library.entity.*;
import pl.library.repository.*;
import pl.library.service.LibraryService;

public class Main {
    public static void main(String[] args) {
        // Tworzenie fabryki i menedżera encji
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("LibraryBase");
        EntityManager em = emf.createEntityManager();

        // Inicjalizacja repozytoriów
        BookRepositoryImpl bookRepo = new BookRepositoryImpl();
        BorrowerRepositoryImpl borrowerRepo = new BorrowerRepositoryImpl();
        LoanRepositoryImpl loanRepo = new LoanRepositoryImpl();

        // Ręczne wstrzyknięcie EntityManager do repozytoriów
        injectEntityManager(bookRepo, em);
        injectEntityManager(borrowerRepo, em);
        injectEntityManager(loanRepo, em);

        // Tworzenie serwisu z repozytoriami
        LibraryService service = new LibraryService(bookRepo, borrowerRepo, loanRepo);

        EntityTransaction tx = em.getTransaction();

        // Wierszy do bazy
        try {
            tx.begin();

            Book book1 = new Book("Main book");
            Student student = new Student("Janusz", "Biedak");
            Professor prof = new Professor("Andrzej", "Passat");

            em.persist(book1);
            em.persist(student);
            em.persist(prof);

            tx.commit();

        } catch (Exception e) {
            tx.rollback();
            e.printStackTrace();
        }

        System.out.println("Biblioteka gotowa. Uruchom testy, aby dodać dane i sprawdzić logikę.");
    }

    private static void injectEntityManager(Object repository, EntityManager em) {
        try {
            var field = repository.getClass().getDeclaredField("em");
            field.setAccessible(true);
            field.set(repository, em);
        } catch (Exception e) {
            throw new RuntimeException("Nie udało się wstrzyknąć EntityManager do repozytorium " + repository.getClass().getSimpleName(), e);
        }
    }
}