package dao;

import org.bson.Document;
import org.bson.conversions.Bson;
import java.util.List;
import java.util.Optional;

public interface DaoMongo {
    void insert(Document doc);
    Optional<Document> searchOne(Bson filtro);
    List<Document> SearchVarious(Bson filtro, int limite);
}
