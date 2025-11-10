package pl.library.codec;

import org.bson.*;
import org.bson.codecs.*;
import org.bson.codecs.configuration.CodecRegistry;
import pl.library.entity.BorrowerType;
import pl.library.entity.Student;
import pl.library.entity.Professor;

public class BorrowerTypeCodec implements Codec<BorrowerType> {

    @Override
    public BorrowerType decode(BsonReader reader, DecoderContext decoderContext) {
        reader.readStartDocument();
        String type = null;
        int maxBorrows = 0;

        while (reader.readBsonType() != BsonType.END_OF_DOCUMENT) {
            String fieldName = reader.readName();
            if (fieldName.equals("_t")) {
                type = reader.readString();
            } else if (fieldName.equals("max_borrows")) {
                maxBorrows = reader.readInt32();
            } else {
                reader.skipValue();
            }
        }

        reader.readEndDocument();

        if ("STUDENT".equals(type)) {
            return new Student(); // maxBorrows już ustawione w konstruktorze
        } else if ("PROFESSOR".equals(type)) {
            return new Professor();
        } else {
            throw new IllegalArgumentException("Unknown borrower type: " + type);
        }
    }

    @Override
    public void encode(BsonWriter writer, BorrowerType value, EncoderContext encoderContext) {
        writer.writeStartDocument();
        if (value instanceof Student) {
            writer.writeString("_t", "STUDENT");
        } else if (value instanceof Professor) {
            writer.writeString("_t", "PROFESSOR");
        } else {
            throw new IllegalArgumentException("Unknown borrower type: " + value.getClass());
        }
        writer.writeInt32("max_borrows", value.getMaxBorrows());
        writer.writeEndDocument();
    }

    @Override
    public Class<BorrowerType> getEncoderClass() {
        return BorrowerType.class;
    }
}
