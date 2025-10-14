package pl.library;

import jakarta.persistence.*;
import pl.library.entity.*;
import pl.library.service.LibraryService;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("LibraryBase");
        EntityManager em = emf.createEntityManager();

        LibraryService service = new LibraryService();

        try {
            java.lang.reflect.Field f = LibraryService.class.getDeclaredField("em");
            f.setAccessible(true);
            f.set(service, em);
        } catch (Exception e) {
            e.printStackTrace();
        }

        EntityTransaction tx = em.getTransaction();

        // Wierszy do bazy
        try {
            tx.begin();

            Book book1 = new Book("Clean Code");
            Student student = new Student("Jan", "Kowalski");
            Professor prof = new Professor("Anna", "Nowak");

            em.persist(book1);
            em.persist(student);
            em.persist(prof);

            tx.commit();

        } catch (Exception e) {
            tx.rollback();
            e.printStackTrace();
        }

    }
}

