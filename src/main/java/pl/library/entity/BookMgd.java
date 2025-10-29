package pl.library.entity;

import org.bson.codecs.pojo.annotations.BsonCreator;
import org.bson.codecs.pojo.annotations.BsonProperty;

public class BookMgd extends AbstractEntityMgd {

    @BsonProperty("title")
    private String title;

    @BsonProperty("available")
    private boolean available;

    @BsonProperty("version")
    private Long version;

    @BsonCreator
    public BookMgd(
            @BsonProperty("_id") UniqueIdMgd entityId,
            @BsonProperty("title") String title,
            @BsonProperty("available") boolean available,
            @BsonProperty("version") Long version
    ) {
        super(entityId);
        this.title = title;
        this.available = available;
        this.version = version;
    }

    public String getTitle() {
        return title;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public Long getVersion() {
        return version;
    }
}
