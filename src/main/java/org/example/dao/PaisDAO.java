package org.example.dao;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Updates;
import org.bson.Document;
import static com.mongodb.client.model.Filters.eq;
import java.nio.file.Files;
import java.nio.file.Paths;

public class PaisDAO {
    private final MongoCollection<Document> collection;

    public PaisDAO(MongoDatabase db) {
        this.collection = db.getCollection("paises");
    }

    // Método para inserir importando JSON
    public void importarDesdeJSON(String ruta, Object idPresidente) {
        try {
            String contido = new String(Files.readAllBytes(Paths.get(ruta)));
            Document doc = Document.parse(contido);
            doc.append("id_presidente", idPresidente);
            collection.insertOne(doc);
            System.out.println("País inserido correctamente dende JSON.");
        } catch (Exception e) {
            System.err.println("Erro ao importar JSON: " + e.getMessage());
        }
    }

    // Método para ler os datos
    public void lerTodo() {
        System.out.println("\n--- DATOS NA COLECCIÓN PAISES ---");
        if (collection.countDocuments() == 0) {
            System.out.println("A colección está baleira.");
        } else {
            for (Document d : collection.find()) {
                System.out.println(d.toJson());
            }
        }
    }

    // Método para modificar datos
    public void modificarOrganizacion(String nomePais, String novaOrg) {
        collection.updateOne(eq("nome", nomePais), Updates.set("organizacion", novaOrg));
        System.out.println("Modificado: " + nomePais + " agora é " + novaOrg);
    }

    // Método para eliminar datos
    public void eliminarPorNome(String nomePais) {
        collection.deleteOne(eq("nome", nomePais));
        System.out.println("Eliminado: " + nomePais);
    }
}
