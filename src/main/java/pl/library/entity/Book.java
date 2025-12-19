package pl.library.entity;

import java.io.Serializable;

public class Book implements Serializable {

    private Long id;

    private String title;

    private int available;

    @Override
    public boolean equals(Object obj) {
        return this.id.equals(((Book) obj).id)
                && this.title.equals(((Book) obj).title)
                && this.available == ((Book) obj).available;
    }

    public Book(String title, int available) {
        this.title = title;
        this.available = 0;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int isAvailable() {
        return available;
    }

}