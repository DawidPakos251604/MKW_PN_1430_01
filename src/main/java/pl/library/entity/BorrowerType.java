package pl.library.entity;

import lombok.NoArgsConstructor;
import org.bson.codecs.pojo.annotations.BsonCreator;
import org.bson.codecs.pojo.annotations.BsonDiscriminator;
import org.bson.codecs.pojo.annotations.BsonProperty;

@NoArgsConstructor
@BsonDiscriminator(value = "BORROWER_TYPE", key = "_t")
public abstract class BorrowerType {

    @BsonProperty("max_borrows")
    private int maxBorrows;

    public BorrowerType(int maxBorrows) {
        this.maxBorrows = maxBorrows;
    }

    public int getMaxBorrows() {
        return maxBorrows;
    }
}
