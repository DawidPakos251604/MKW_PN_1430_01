package pl.library.entity;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.codecs.pojo.annotations.BsonProperty;
import org.bson.types.ObjectId;
import pl.library.Serializer.*;

@Getter
@Setter
@NoArgsConstructor
public abstract class AbstractEntity {

    @BsonId
    @BsonProperty("_id")
    @JsonSerialize(using = ObjectIdSerializer.class)
    @JsonDeserialize(using = ObjectIdDeserializer.class)
    private ObjectId id;


    public AbstractEntity(ObjectId id) {
        this.id = id;
    }

    public ObjectId getId() {
        return id;
    }
}
