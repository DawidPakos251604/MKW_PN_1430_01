package pl.library.repository;

import org.junit.jupiter.api.*;
import pl.library.entity.LoansByBook;
import pl.library.entity.LoansByBorrower;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class LoansRepositoryTest {

    private LoansByBookRepository loansByBookRepository;
    private LoansByBorrowerRepository loansByBorrowerRepository;

    @BeforeAll
    void setup() {
        loansByBookRepository = new LoansByBookRepository(true);
        loansByBorrowerRepository = new LoansByBorrowerRepository(true);
    }

    @AfterAll
    void teardown() throws Exception {
        if (loansByBookRepository != null) loansByBookRepository.close();
        if (loansByBorrowerRepository != null) loansByBorrowerRepository.close();
    }

    @Test
    @DisplayName("CRUD dla LoansByBook")
    void testLoansByBookCRUD() {
        UUID bookId = UUID.randomUUID();
        UUID loanId = UUID.randomUUID();
        UUID borrowerId = UUID.randomUUID();

        LoansByBook loan = new LoansByBook(bookId, loanId, borrowerId);

        // CREATE
        assertDoesNotThrow(() -> loansByBookRepository.insertLoan(loan));

        // READ
        LoansByBook fetched = loansByBookRepository.findLoan(bookId, loanId);
        assertNotNull(fetched);
        assertEquals(borrowerId, fetched.getBorrowerId());

        // DELETE
        assertDoesNotThrow(() -> loansByBookRepository.deleteLoan(fetched));

        // READ po DELETE
        LoansByBook deleted = loansByBookRepository.findLoan(bookId, loanId);
        assertNull(deleted);
    }

    @Test
    @DisplayName("CRUD dla LoansByBorrower")
    void testLoansByBorrowerCRUD() {
        UUID borrowerId = UUID.randomUUID();
        UUID loanId = UUID.randomUUID();

        Map<String, UUID> booksMap = new HashMap<>();
        booksMap.put("book1", UUID.randomUUID());

        List<Map<String, UUID>> booksList = new ArrayList<>();
        booksList.add(booksMap);

        LoansByBorrower loan = new LoansByBorrower(borrowerId, loanId, booksList);

        // CREATE
        assertDoesNotThrow(() -> loansByBorrowerRepository.insertLoan(loan));

        // READ
        LoansByBorrower fetched = loansByBorrowerRepository.findLoan(borrowerId, loanId);
        assertNotNull(fetched);
        assertEquals(1, fetched.getBooksUUID().size());
        assertEquals(booksMap, fetched.getBooksUUID().get(0));

        // FIND ALL LOANS
        List<LoansByBorrower> allLoans = loansByBorrowerRepository.findAllLoans(borrowerId);
        assertTrue(allLoans.size() >= 1);

        // DELETE
        assertDoesNotThrow(() -> loansByBorrowerRepository.deleteLoan(fetched));

        // READ po DELETE
        LoansByBorrower deleted = loansByBorrowerRepository.findLoan(borrowerId, loanId);
        assertNull(deleted);
    }

    @Test
    void testLoansDenormalizationConsistency() {
        UUID bookId = UUID.randomUUID();
        UUID borrowerId = UUID.randomUUID();
        UUID loanId = UUID.randomUUID();

        LoansByBook byBook = new LoansByBook(bookId, loanId, borrowerId);

        Map<String, UUID> bookMap = Map.of("bookId", bookId);
        LoansByBorrower byBorrower =
                new LoansByBorrower(borrowerId, loanId, List.of(bookMap));

        loansByBookRepository.insertLoan(byBook);
        loansByBorrowerRepository.insertLoan(byBorrower);

        LoansByBook fetchedByBook =
                loansByBookRepository.findLoan(bookId, loanId);
        LoansByBorrower fetchedByBorrower =
                loansByBorrowerRepository.findLoan(borrowerId, loanId);

        assertNotNull(fetchedByBook);
        assertNotNull(fetchedByBorrower);

        assertEquals(
                fetchedByBook.getBorrowerId(),
                fetchedByBorrower.getBorrowerUUID()
        );

        loansByBookRepository.deleteLoan(fetchedByBook);
        loansByBorrowerRepository.deleteLoan(fetchedByBorrower);
    }
}
