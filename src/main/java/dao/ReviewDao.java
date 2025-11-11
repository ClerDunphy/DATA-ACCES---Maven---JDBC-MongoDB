package dao;

import com.mongodb.client.*;
import model.Excursion;
import model.Review;
import org.bson.Document;
import org.bson.conversions.Bson;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class ReviewDao implements DaoMongo {

    private final MongoCollection<Document> col =
            ConnectionMongoDB.getDatabase().getCollection("reviews");

    @Override
    public void insert(Document doc) {
        if (!Review.isValid(doc)) {
            throw new IllegalArgumentException("Documento inválido: faltan campos obligatorios");
        }
        col.insertOne(doc);
    }

    @Override
    public Optional<Document> searchOne(Bson filtro) {
        return Optional.empty();
    }

    @Override
    public List<Document> SearchVarious(Bson filter, int limit) {
        List<Document> reviewsList = new ArrayList<>();
        try (MongoCursor<Document> cursor = col.find(filter).limit(limit).iterator()) {
            while (cursor.hasNext()) {
                reviewsList.add(cursor.next());
            }
        }
        return reviewsList;
    }
}
