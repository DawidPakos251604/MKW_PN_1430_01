package pl.library.entity;

import java.util.UUID;

public class Book {

    private UUID bookId;

    private String title;

    private int available;

    public Book() {}

    public Book(UUID bookId, String title, int available) {
        this.bookId = bookId;
        this.title = title;
        this.available = available;
    }

    public UUID getBookId() { return bookId; }

    public String getTitle() {
        return title;
    }

    public int isAvailable() {
        return available;
    }

}