package pl.library.repository;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.MongoCredential;
import com.mongodb.client.*;
import org.bson.UuidRepresentation;
import org.bson.codecs.configuration.*;
import org.bson.codecs.pojo.Conventions;
import org.bson.codecs.pojo.PojoCodecProvider;
import pl.library.codec.BorrowerTypeCodec;
import pl.library.entity.Borrower;
import pl.library.entity.BorrowerType;
import pl.library.entity.Professor;
import pl.library.entity.Student;

import java.util.List;

abstract class AbstractMongoRepository implements AutoCloseable {
    private ConnectionString connectionString = new ConnectionString(
            "mongodb://mongodb1:27017,mongodb2:27018,mongodb3:27019/?replicaSet=replica_set_single");
    private MongoCredential credential = MongoCredential.createCredential(
            "admin", "admin", "adminpassword".toCharArray());
    private CodecRegistry pojoCodecRegistry = CodecRegistries.fromRegistries(
            CodecRegistries.fromCodecs(new BorrowerTypeCodec()),
            CodecRegistries.fromProviders(
                    PojoCodecProvider.builder()
                            .automatic(true)
                            .register(Student.class, Professor.class, Borrower.class)
                            .conventions(List.of(Conventions.ANNOTATION_CONVENTION))
                            .build()
            )
    );
    protected MongoClient mongoClient;
    protected MongoDatabase loanABookDB;

    protected AbstractMongoRepository() {
        initDbConnection();
    }

    private void initDbConnection() {
        MongoClientSettings settings = MongoClientSettings.builder()
                .credential(credential)
                .applyConnectionString(connectionString)
                .uuidRepresentation(UuidRepresentation.STANDARD)
                .build();
        mongoClient = MongoClients.create(settings);
        loanABookDB = mongoClient.getDatabase("loanbook")
                .withCodecRegistry(CodecRegistries.fromRegistries(
                        MongoClientSettings.getDefaultCodecRegistry(),
                        pojoCodecRegistry
                ));
    }

    @Override
    public void close() {
        if (mongoClient != null) {
            mongoClient.close();
        }
    }
}