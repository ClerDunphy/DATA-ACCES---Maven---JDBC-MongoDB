package model;

import org.bson.Document;

public final class Review {

    public static final String COLLECTION_NAME = "reviews";

    // Constructor privado → clase de utilidad (solo métodos estáticos)
    private void ReviewModel() {}

    public static Document create(int idExc, String comment, int rate) {
        return new Document("IdExcursion", idExc)
                .append("Comment", comment)
                .append("Rating", rate);
    }

    public static boolean isValid(Document doc) {
        if (doc == null) return false;
        return doc.containsKey("IdExcursion")
                && doc.containsKey("Comment")
                && doc.containsKey("Rating");
    }

    //es como si preparáramos toString de JDBC que vimos anteriormente
    public static String resumen(Document doc) {
        if (doc == null) return "(document null)";
        return "Excursion review [idExcursion=" + doc.get("IdExcursion")
                + ", comment='" + doc.get("Comment") + '\''
                + ", rating=" + doc.get("Rating") + "]";
    }
}
