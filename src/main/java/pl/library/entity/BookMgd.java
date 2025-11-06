package pl.library.entity;

import org.bson.codecs.pojo.annotations.BsonCreator;
import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.codecs.pojo.annotations.BsonProperty;
import org.bson.types.ObjectId;

import java.io.Serializable;

public class BookMgd implements Serializable {

    @BsonId
    private ObjectId _id;

    @BsonProperty("title")
    private String title;

    @BsonProperty("available")
    private int available;

    public BookMgd() {};

    public BookMgd(String title, int available) {
        this._id = new ObjectId();
        this.title = title;
        this.available = available;
    }

    public ObjectId getId() {return _id;}

    public String getTitle() {
        return title;
    }

    public int isAvailable() {
        return available;
    }

}
