package pl.library.entity;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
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

    @JsonCreator
    public AbstractEntity(@JsonProperty("_id") ObjectId id) {
        this.id = id != null ? id : new ObjectId();
    }

    public ObjectId getId() {
        return id;
    }
}

