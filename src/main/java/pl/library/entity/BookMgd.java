package pl.library.entity;

import org.bson.codecs.pojo.annotations.BsonCreator;
import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.codecs.pojo.annotations.BsonProperty;
import org.bson.types.ObjectId;

import java.io.Serializable;

public class BookMgd implements Serializable {

    @BsonId
    @BsonProperty("_id")
    private ObjectId _id;
    private String title;
    private int available;

    public BookMgd() {}

    public BookMgd(String title, int available) {
        this.title = title;
        this.available = available;
    }


    public ObjectId getId() {
        return _id;
    }

    public void setId(ObjectId id) {
        this._id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getAvailable() {
        return available;
    }

    public void setAvailable(int available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return "BookMgd{" +
                "id=" + _id +
                ", title='" + title + '\'' +
                ", available=" + available +
                '}';
    }


}
