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

        System.out.println("Biblioteka gotowa. Uruchom testy, aby dodać dane i sprawdzić logikę.");
    }
}