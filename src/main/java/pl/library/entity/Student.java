package pl.library.entity;

import org.bson.codecs.pojo.annotations.BsonDiscriminator;

@BsonDiscriminator(value = "STUDENT", key = "_t")
public class Student extends BorrowerType {

    public Student() {
        super(3); // max 3 książki
    }
}
