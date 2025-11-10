package pl.library.service;

import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.CreateCollectionOptions;
import com.mongodb.client.model.ValidationAction;
import com.mongodb.client.model.ValidationOptions;
import org.bson.Document;

import java.util.ArrayList;

public class LibraryInitializer {

    private final MongoDatabase db;

    public LibraryInitializer(MongoDatabase db) {
        this.db = db;
    }

    public void createBooksCollection() {
        ValidationOptions booksValidation = new ValidationOptions().validator(
                Document.parse("""
                        {
                          $jsonSchema: {
                            bsonType: "object",
                            required: ["_id", "title","available"],
                            properties: {
                               "_id": {
                                 "bsonType": "objectId"
                               },
                              title: {
                                bsonType: "string",
                                minLength: 1,
                                maxLength: 30,
                                description: "Title is required and must be a string"
                              },
                              available: {
                                bsonType: "int",
                                minimum: 0,
                                maximum: 1,
                                description: "Must be 1 for borrowed and 0 for available"
                              }
                            }
                          }
                        }
                        """)
        ).validationAction(ValidationAction.ERROR);

        CreateCollectionOptions options = new CreateCollectionOptions().validationOptions(booksValidation);

        if (!collectionExists("books")) {
            db.createCollection("books", options);
        }
    }

    public void createBorrowersCollection() {
        ValidationOptions borrowerValidation = new ValidationOptions().validator(
                Document.parse("""
                             {
                               "$jsonSchema": {
                                 "bsonType": "object",
                                 "required": ["_id", "firstname", "lastname", "borrowertype", "loans"],
                                 "properties": {
                                   "_id": { "bsonType": "objectId" },
                                   "firstname": { "bsonType": "string", "minLength": 1, "maxLength": 20 },
                                   "lastname": { "bsonType": "string", "minLength": 1, "maxLength": 20 },
                                   "borrowertype": {
                                     "bsonType": "object",
                                     "required": ["_t", "max_borrows"],
                                     "properties": {
                                       "_t": { "bsonType": "string" },
                                       "max_borrows": { "bsonType": "int", "minimum": 1 }
                                     }
                                   },
                                   "loans": {
                                     "bsonType": "array",
                                     "items": { "bsonType": "objectId" }
                                   }
                                 }
                               }
                             }
                            """)
        ).validationAction(ValidationAction.ERROR);

        CreateCollectionOptions options = new CreateCollectionOptions().validationOptions(borrowerValidation);

        if (!collectionExists("borrowers")) {
            db.createCollection("borrowers", options);
        }
    }

    private boolean collectionExists(String name) {
        return db.listCollectionNames()
                .into(new ArrayList<>())
                .stream()
                .anyMatch(n -> n != null && n.equals(name));
    }
}
