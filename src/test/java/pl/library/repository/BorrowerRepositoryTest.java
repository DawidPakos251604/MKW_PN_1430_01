package pl.library.repository;

import com.mongodb.client.MongoCollection;
import org.bson.Document;
import org.junit.jupiter.api.*;
import pl.library.entity.*;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class BorrowerRepositoryTest {

    private BorrowerRepositoryImpl borrowerRepository;
    private MongoCollection<Borrower> collectionBorrower;
    private List<Borrower> backupDataBorrower;

    BorrowerType student = new Student();
    BorrowerType professor = new Professor();

    @BeforeAll
    void setUp() {
        borrowerRepository = new BorrowerRepositoryImpl();
        collectionBorrower = borrowerRepository.getMongoCollection();
        backupDataBorrower = collectionBorrower.find().into(new ArrayList<>());
        collectionBorrower.deleteMany(new Document());
    }

    @AfterEach
    void clean() {
        collectionBorrower.deleteMany(new Document());
    }

    @AfterAll
    void tearDown() {
        if (!backupDataBorrower.isEmpty()) {
            collectionBorrower.insertMany(backupDataBorrower);
        }
        borrowerRepository.close();
    }

    @Test
    void testAddAndFind() {
        Borrower borrowerStudent = new Borrower("Anna", "Kowalska", student);
        Borrower borrowerProfessor = new Borrower("Jan", "Nowak", professor);
        borrowerRepository.add(borrowerStudent);
        borrowerRepository.add(borrowerProfessor);

        Borrower foundStudent = borrowerRepository.findById(borrowerStudent.getId());
        assertNotNull(foundStudent);
        assertEquals(borrowerStudent.getId(), foundStudent.getId());
        assertEquals("Anna", foundStudent.getFirstname());
        assertEquals("Kowalska", foundStudent.getLastname());
        assertEquals(student.getClass() , foundStudent.getBorrowerType().getClass());
        assertNotEquals(professor.getClass() , foundStudent.getBorrowerType().getClass());
        assertEquals(3 , foundStudent.getMaxBorrows());
        assertEquals(0 , foundStudent.getCurrentLoans().size());
        assertEquals(borrowerStudent.getId(), foundStudent.getId());

        Borrower foundProfessor = borrowerRepository.findById(borrowerProfessor.getId());
        assertNotNull(foundProfessor);
        assertEquals(borrowerProfessor.getId(), foundProfessor.getId());
        assertEquals("Jan", foundProfessor.getFirstname());
        assertEquals("Nowak", foundProfessor.getLastname());
        assertEquals(professor.getClass() , foundProfessor.getBorrowerType().getClass());
        assertNotEquals(student.getClass() , foundProfessor.getBorrowerType().getClass());
        assertEquals(5 , foundProfessor.getMaxBorrows());
        assertEquals(0 , foundProfessor.getCurrentLoans().size());
        assertEquals(borrowerProfessor.getId(), foundProfessor.getId());
    }

    @Test
    void testFindAll() {
        Borrower borrowerStudent = new Borrower("Anna", "Kowalska", student);
        Borrower borrowerProfessor = new Borrower("Jan", "Nowak", professor);
        borrowerRepository.add(borrowerStudent);
        borrowerRepository.add(borrowerProfessor);

        assertEquals(2, borrowerRepository.findAll().size());
    }

    @Test
    void testUpdateLastName() {
        Borrower borrowerStudent = new Borrower("Anna", "Kowalska", student);
        Borrower borrowerProfessor = new Borrower("Jan", "Nowak", professor);
        borrowerRepository.add(borrowerStudent);
        borrowerRepository.add(borrowerProfessor);

        Borrower foundStudentBefore = borrowerRepository.findById(borrowerStudent.getId());
        assertNotNull(foundStudentBefore);
        assertEquals("Kowalska", foundStudentBefore.getLastname());

        Borrower foundProfessorBefore = borrowerRepository.findById(borrowerProfessor.getId());
        assertNotNull(foundProfessorBefore);
        assertEquals("Nowak", foundProfessorBefore.getLastname());

        borrowerRepository.updateLastName(borrowerStudent.getId(), "Robak");
        borrowerRepository.updateLastName(borrowerProfessor.getId(), "Robak");

        Borrower foundStudentAfter = borrowerRepository.findById(borrowerStudent.getId());
        assertNotNull(foundStudentAfter);
        assertEquals("Robak", foundStudentAfter.getLastname());
        assertNotEquals(foundStudentBefore.getLastname(), foundStudentAfter.getLastname());

        Borrower foundProfessorAfter = borrowerRepository.findById(borrowerProfessor.getId());
        assertNotNull(foundProfessorAfter);
        assertEquals("Robak", foundProfessorAfter.getLastname());
        assertNotEquals(foundProfessorBefore.getLastname(), foundProfessorAfter.getLastname());
    }

    @Test
    void testDelete() {
        Borrower borrowerStudent = new Borrower("Anna", "Kowalska", student);
        Borrower borrowerProfessor = new Borrower("Jan", "Nowak", professor);
        borrowerRepository.add(borrowerStudent);
        borrowerRepository.add(borrowerProfessor);

        assertEquals(2, borrowerRepository.findAll().size());

        borrowerRepository.delete(borrowerStudent.getId());
        assertEquals(1, borrowerRepository.findAll().size());
        borrowerRepository.delete(borrowerProfessor.getId());
        assertEquals(0, borrowerRepository.findAll().size());
    }

    @Test
    void testAddRemoveBorrowedBook() {
        Book book = new Book("Pan Tadeusz", 0);
        Borrower borrowerStudent = new Borrower("Anna", "Kowalska", student);
        borrowerRepository.add(borrowerStudent);

        Borrower borrowerBeforeAddBook = borrowerRepository.findById(borrowerStudent.getId());
        assertEquals(0, borrowerBeforeAddBook.getCurrentLoans().size());
        assertFalse(borrowerRepository.hasBook(borrowerStudent.getId(), book.getId()));

        borrowerRepository.addBorrowedBook(borrowerStudent.getId(), book.getId());
        Borrower borrowerAfterAddBook = borrowerRepository.findById(borrowerStudent.getId());
        assertEquals(1, borrowerAfterAddBook.getCurrentLoans().size());
        assertTrue(borrowerRepository.hasBook(borrowerStudent.getId(), book.getId()));

        borrowerRepository.removeBorrowedBook(borrowerStudent.getId(), book.getId());
        Borrower borrowerAfterRemoveBook = borrowerRepository.findById(borrowerStudent.getId());
        assertEquals(0, borrowerAfterRemoveBook.getCurrentLoans().size());
        assertFalse(borrowerRepository.hasBook(borrowerStudent.getId(), book.getId()));
    }
}
