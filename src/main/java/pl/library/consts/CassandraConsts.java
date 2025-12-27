package pl.library.consts;

import com.datastax.oss.driver.api.core.CqlIdentifier;

public class CassandraConsts {

    public static final String DEFAULT_NAMESPACE = "library";
    public static final CqlIdentifier DEFAULT_NAMESPACE_CQL = CqlIdentifier.fromCql("library");

    //Book section
    public static final String BOOK_TABLE_NAME = "book";
    public static final CqlIdentifier BOOK_TABLE_NAME_CQL = CqlIdentifier.fromCql("book");

    public static final String BOOK_ID_NAME = "book_id";
    public static final CqlIdentifier BOOK_ID_NAME_CQL = CqlIdentifier.fromCql("book_id");

    public static final String BOOK_TITLE_NAME = "title";
    public static final CqlIdentifier BOOK_TITLE_NAME_CQL = CqlIdentifier.fromCql("title");

    public static final String BOOK_AVAILABLE_NAME = "available";
    public static final CqlIdentifier BOOK_AVAILABLE_NAME_CQL = CqlIdentifier.fromCql("available");

    //Borrower section
    public static final String BORROWER_TABLE_NAME = "borrower";
    public static final CqlIdentifier BORROWER_TABLE_NAME_CQL = CqlIdentifier.fromCql("borrower");

    public static final String BORROWER_ID_NAME = "borrower_id";
    public static final CqlIdentifier BORROWER_ID_NAME_CQL = CqlIdentifier.fromCql("borrower_id");

    public static final String BORROWER_FIRSTNAME_NAME = "firstname";
    public static final CqlIdentifier BORROWER_FIRSTNAME_NAME_CQL = CqlIdentifier.fromCql("firstname");

    public static final String BORROWER_LASTNAME_NAME = "lastname";
    public static final CqlIdentifier BORROWER_LASTNAME_NAME_CQL = CqlIdentifier.fromCql("lastname");

    public static final String BORROWER_TYPE_NAME = "borrower_type";
    public static final CqlIdentifier BORROWER_TYPE_NAME_CQL = CqlIdentifier.fromCql("borrower_type");

    //BorrowerType section
//    public static final String BORROWER_TYPE_MAX_BORROWS_NAME = "max_borrows";
//    public static final CqlIdentifier BORROWER_TYPE_MAX_BORROWS_NAME_CQL = CqlIdentifier.fromCql("max_borrows");

    //LoansByBook section
    public static final String LOANS_BY_BOOK_TABLE_NAME = "loans_by_book";
    public static final CqlIdentifier LOANS_BY_BOOK_TABLE_NAME_CQL = CqlIdentifier.fromCql("loans_by_book");

    public static final String LOAN_BY_BOOK_ID_NAME = "loan_by_book_id";
    public static final CqlIdentifier LOAN_BY_BOOK_ID_NAME_CQL = CqlIdentifier.fromCql("loan_by_book_id");

    public static final String LOAN_ID_NAME = "loan_id";
    public static final CqlIdentifier LOAN_ID_NAME_CQL = CqlIdentifier.fromCql("loan_id");

    //LoansByBorrower section
    public static final String LOANS_BY_BORROWER_TABLE_NAME = "loans_by_borrower";
    public static final CqlIdentifier LOANS_BY_BORROWER_TABLE_NAME_CQL = CqlIdentifier.fromCql("loans_by_borrower");

    public static final String LOAN_BY_BORROWER_ID_NAME = "loans_by_borrower_id";
    public static final CqlIdentifier LOAN_BY_BORROWER_ID_NAME_CQL = CqlIdentifier.fromCql("loans_by_borrower_id");

    public static final String LOAN_BY_BORROWER_BOOKS_NAME = "loans_by_borrower_books";
    public static final CqlIdentifier LOAN_BY_BORROWER_BOOKS_NAME_CQL = CqlIdentifier.fromCql("loans_by_borrower_books");

}