package pl.library.entity;

import org.bson.codecs.pojo.annotations.BsonCreator;
import org.bson.codecs.pojo.annotations.BsonProperty;
import org.bson.types.ObjectId;

public class BookMgd extends AbstractEntityMgd {

    @BsonProperty("title")
    private String title;

    @BsonProperty("available")
    private int available;

    @BsonCreator
    public BookMgd(
            @BsonProperty("_id") ObjectId entityId,
            @BsonProperty("title") String title,
            @BsonProperty("available") int available
    ) {
        super(entityId);
        this.title = title;
        this.available = available;
    }

    public String getTitle() {
        return title;
    }

    public int isAvailable() {
        return available;
    }

}
