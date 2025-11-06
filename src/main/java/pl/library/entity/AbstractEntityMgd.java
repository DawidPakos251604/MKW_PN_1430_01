package pl.library.entity;

import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.codecs.pojo.annotations.BsonProperty;
import org.bson.types.ObjectId;

import java.io.Serializable;

public abstract class AbstractEntityMgd implements Serializable {

    @BsonProperty("_id")
    private ObjectId entityId;

    public AbstractEntityMgd(ObjectId entityId) {
        this.entityId = entityId;
    }

    public ObjectId getEntityId() {
        return entityId;
    }
}
