package pl.library.service;

import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.CreateCollectionOptions;
import com.mongodb.client.model.ValidationAction;
import com.mongodb.client.model.ValidationOptions;
import org.bson.Document;

public class LibraryInitializer {

    private final MongoDatabase db;

    public LibraryInitializer(MongoDatabase db) {
        this.db = db;
    }

    public void createCollectionsWithValidation() {
        createBooksCollection();
        createBorrowersCollection();
    }

    private void createBooksCollection() {
        ValidationOptions booksValidation = new ValidationOptions().validator(
                Document.parse("""
                        {
                          $jsonSchema: {
                            bsonType: "object",
                            required: ["title","available"],
                            properties: {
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
                                description: "Must be 1 for rented and 0 for available"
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

    private void createBorrowersCollection() {
        ValidationOptions borrowerValidation = new ValidationOptions().validator(
                Document.parse("""
                        {
                          $jsonSchema: {
                             "bsonType": "object",
                             "required": ["type", "maxBooks", "currentlyBorrowedCount", "currentlyBorrowed"],
                             "properties": {
                               "_id": {
                                 "bsonType": "objectId"
                               },
                               "type": {
                                 "bsonType": "string",
                                 "enum": ["student", "professor"]
                               },
                               "maxBooks": {
                                 "bsonType": "int",
                                 "minimum": 1,
                                 "maximum": 5
                               },
                               "currentlyBorrowedCount": {
                                 "bsonType": "int",
                                 "minimum": 0,
                                 "maximum": 5
                               },
                               "currentlyBorrowed": {
                                 "bsonType": "array",
                                 "items": {
                                   "bsonType": "string"
                                 }
                               }
                             },
                             "oneOf": [
                               {
                                 "properties": {
                                   "type": { "enum": ["student"] },
                                   "maxBooks": { "maximum": 3 },
                                   "currentlyBorrowedCount": { "maximum": 3 },
                                   "currentlyBorrowed": {
                                     "maxItems": 3
                                   }
                                 }
                               },
                               {
                                 "properties": {
                                   "type": { "enum": ["professor"] },
                                   "maxBooks": { "maximum": 5 },
                                   "currentlyBorrowedCount": { "maximum": 5 },
                                   "currentlyBorrowed": {
                                     "maxItems": 5
                                   }
                                 }
                               }
                             ]
                           }
                        }
                        """)
        ).validationAction(ValidationAction.ERROR);

        CreateCollectionOptions options = new CreateCollectionOptions().validationOptions(borrowerValidation);

        if (!collectionExists("borrowers")) {
            db.createCollection("borrowers", options);
        }
    }

    // pomocnicza metoda do sprawdzenia, czy kolekcja już istnieje
    private boolean collectionExists(String name) {
        return db.listCollectionNames().into(new java.util.ArrayList<>()).contains(name);
    }
}
