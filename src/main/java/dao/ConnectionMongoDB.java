package dao;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class ConnectionMongoDB {

    private static final String URI = "mongodb://localhost:27017";
    private static final String DB_NAME = "excursionsData";

    private static MongoClient client;

    public static MongoDatabase getDatabase() {
        if (client == null) {
            client = MongoClients.create(URI);
        }
        MongoDatabase db = client.getDatabase(DB_NAME);
        ensureReviewCollection(db);
        return db;
    }

    private static void ensureReviewCollection(MongoDatabase db) {
        boolean exists = false;

        for (String name : db.listCollectionNames()) {
            if (name.equals("reviews")) {
                exists = true;
                break;
            }
        }

        if (!exists) {
            System.out.println("Review collection doesn't exists, it's gonna be created.");
            db.createCollection("reviews");
            System.out.println("Review collection created successfully.");
        }
    }

    public static void close() {
        if (client != null) client.close();
    }
}
