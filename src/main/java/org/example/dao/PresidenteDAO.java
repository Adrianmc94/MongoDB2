package org.example.dao;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.bson.types.ObjectId;
import static com.mongodb.client.model.Filters.eq;

public class PresidenteDAO {
    private final MongoCollection<Document> collection;

    public PresidenteDAO(MongoDatabase db) {
        this.collection = db.getCollection("presidentes");
    }

    // Inserir un presidente e devolver o seu ID para usalo no Pais
    public ObjectId inserirPresidente(String nome, int idade, String partido) {
        Document doc = new Document("nome", nome)
                .append("idade", idade)
                .append("partido", partido);
        collection.insertOne(doc);
        System.out.println("Presidente creado: " + nome);
        return doc.getObjectId("_id");
    }

    // Método para ler (opcional, pero bo para completar o CRUD)
    public void lerPresidentes() {
        for (Document d : collection.find()) {
            System.out.println(d.toJson());
        }
    }
}