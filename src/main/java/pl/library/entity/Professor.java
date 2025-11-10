package pl.library.entity;

import org.bson.codecs.pojo.annotations.BsonDiscriminator;

@BsonDiscriminator(value = "PROFESSOR", key = "_t")
public class Professor extends BorrowerType {

    public Professor() {
        super(5); // max 5 książek
    }
}
