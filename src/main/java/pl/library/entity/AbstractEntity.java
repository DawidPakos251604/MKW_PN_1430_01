package pl.library.entity;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.codecs.pojo.annotations.BsonProperty;
import org.bson.types.ObjectId;

@Getter
@Setter
@NoArgsConstructor
public abstract class AbstractEntity {

    @BsonId
    @BsonProperty("_id")
    private ObjectId id;

    public AbstractEntity(ObjectId id) {
        this.id = id;
    }

    public ObjectId getId() {
        return id;
    }
}
