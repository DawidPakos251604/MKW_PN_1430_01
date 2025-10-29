package pl.library.entity;

import org.bson.types.ObjectId;

public class UniqueIdMgd {

    private ObjectId id;

    public UniqueIdMgd() {
        this.id = new ObjectId();
    }

    public UniqueIdMgd(ObjectId id) {
        this.id = id;
    }

    public ObjectId getId() {
        return id;
    }

    @Override
    public String toString() {
        return id.toHexString();
    }
}
