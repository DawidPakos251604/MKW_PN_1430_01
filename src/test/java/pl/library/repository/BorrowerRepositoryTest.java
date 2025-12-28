package pl.library.repository;

import org.junit.jupiter.api.*;
import pl.library.entity.Borrower;
import pl.library.entity.Professor;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class BorrowerRepositoryTest {

    private BorrowerRepository borrowerRepository;

    @BeforeAll
    void setup() {
        // Tworzymy repozytorium i tabele
        borrowerRepository = new BorrowerRepository(true);
    }

    @AfterAll
    void teardown() throws Exception {
        if (borrowerRepository != null) borrowerRepository.close();
    }

    @Test
    void testCount() {
        assertDoesNotThrow(() -> {
            long count = borrowerRepository.count();
            System.out.println("Current borrower count: " + count);
        });
    }

    @Test
    void testBorrowerCRUD() {
        UUID borrowerId = UUID.randomUUID();

        Professor professor = new Professor(borrowerId, "Jan", "Kowalski");

        // CREATE
        assertDoesNotThrow(() -> borrowerRepository.insertBorrower(professor));

        // READ
        Borrower fetched = borrowerRepository.findById(borrowerId);
        assertNotNull(fetched);
        assertEquals("Jan", fetched.getFirstname());
        assertEquals("Kowalski", fetched.getLastname());
        assertEquals("professor", fetched.getDiscriminator());

        // UPDATE
        Professor updatedProfessor = new Professor(borrowerId, "Janusz", "Kowalski");
        assertDoesNotThrow(() -> borrowerRepository.updateBorrower(updatedProfessor));

        Borrower fetchedUpdated = borrowerRepository.findById(borrowerId);
        assertNotNull(fetchedUpdated);
        assertEquals("Janusz", fetchedUpdated.getFirstname());

        // DELETE
        assertDoesNotThrow(() -> borrowerRepository.deleteBorrower(updatedProfessor));
        Borrower deleted = borrowerRepository.findById(borrowerId);
        assertNull(deleted);
    }

    @Test
    void testGetAllBorrowers() {
        Professor p1 = new Professor(UUID.randomUUID(), "Anna", "Nowak");
        Professor p2 = new Professor(UUID.randomUUID(), "Piotr", "Zieliński");

        borrowerRepository.insertBorrower(p1);
        borrowerRepository.insertBorrower(p2);

        List<Borrower> all = borrowerRepository.getAllBorrowers();
        assertTrue(all.size() >= 2);

        // Sprzątanie
        borrowerRepository.deleteBorrower(p1);
        borrowerRepository.deleteBorrower(p2);
    }

    @Test
    void testBorrowerTypeMapping() {
        UUID id = UUID.randomUUID();
        Professor professor = new Professor(id, "Adam", "Nowak");

        borrowerRepository.insertBorrower(professor);

        Borrower fromDb = borrowerRepository.findById(id);
        assertNotNull(fromDb);

        assertEquals("Adam", fromDb.getFirstname());
        assertEquals("Nowak", fromDb.getLastname());
        assertEquals("professor", fromDb.getDiscriminator());

        borrowerRepository.deleteBorrower(fromDb);
    }

}
