package service;

import dao.ReviewDao;
import model.Review;
import model.exceptions.ExcursionException;
import org.bson.Document;
import org.bson.conversions.Bson;

import java.util.List;

import static com.mongodb.client.model.Filters.*;

public class ReviewService {
    private final ReviewDao daoMongo = new ReviewDao();

    public void createCol(Document doc){
        daoMongo.insert(doc);
    }

    public List<Document> searchByRating(int min, int max){
        validationData(min, max);
        Bson filter = and(gte("Rating", min), lte("Rating", max));
        return daoMongo.SearchVarious(filter, 10);
    }

    public void validationData(int min, int max) {
        if (min < 0 || min > 10) throw new ExcursionException("Minimum rating must be between 0 and 10.");
        if (max < 0 || max > 10) throw new ExcursionException("Maximum rating must be between 0 and 10.");
        if (min > max) throw new ExcursionException("Minimum rating cannot be greater than maximum rating.");
    }
}


