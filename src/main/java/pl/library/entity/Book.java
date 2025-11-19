package pl.library.entity;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import lombok.NoArgsConstructor;
import org.bson.codecs.pojo.annotations.BsonCreator;
import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.codecs.pojo.annotations.BsonProperty;
import org.bson.types.ObjectId;
import pl.library.Serializer.ObjectIdDeserializer;
import pl.library.Serializer.ObjectIdSerializer;

import java.io.Serializable;

@NoArgsConstructor
public class Book implements Serializable {

    @BsonId
    @BsonProperty("_id")
    @JsonSerialize(using = ObjectIdSerializer.class)
    @JsonDeserialize(using = ObjectIdDeserializer.class)
    private ObjectId id;

    @BsonProperty("title")
    private String title;

    @BsonProperty("available")
    private int available;

    @BsonCreator
    public Book(
            @BsonProperty("_id") ObjectId id,
            @BsonProperty("title") String title,
            @BsonProperty("available") int available
    ) {
        this.id = (id != null) ? id : new ObjectId(); // automatycznie wygeneruj id, jeśli nie ma
        this.title = title;
        this.available = available;
    }

    @Override
    public boolean equals(Object obj) {
        return this.id.equals(((Book) obj).id)
                && this.title.equals(((Book) obj).title)
                && this.available == ((Book) obj).available;
    }

    public Book(String title, int available) {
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
