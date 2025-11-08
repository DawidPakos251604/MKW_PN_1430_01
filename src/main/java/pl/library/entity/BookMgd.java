package pl.library.entity;

import org.bson.codecs.pojo.annotations.BsonCreator;
import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.codecs.pojo.annotations.BsonProperty;
import org.bson.types.ObjectId;

import java.io.Serializable;

public class BookMgd implements Serializable {

    @BsonId
    @BsonProperty("_id")
    private ObjectId id;

    @BsonProperty("title")
    private String title;

    @BsonProperty("available")
    private int available;

    @BsonCreator
    public BookMgd(
            @BsonProperty("_id") ObjectId id,
            @BsonProperty("title") String title,
            @BsonProperty("available") int available
    ) {
        this.id = (id != null) ? id : new ObjectId(); // automatycznie wygeneruj id, jeśli nie ma
        this.title = title;
        this.available = available;
    }

    public BookMgd(String title, int available) {
        this(null, title, available);
    }

    public ObjectId getId() {return id;}

    public String getTitle() {
        return title;
    }

    public int isAvailable() {
        return available;
    }

}
