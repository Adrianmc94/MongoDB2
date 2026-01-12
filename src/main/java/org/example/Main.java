package org.example;

import com.mongodb.client.MongoDatabase;
import org.example.connection.MongoDBConnection;
import org.example.dao.PaisDAO;
import org.example.dao.PresidenteDAO;
import org.bson.types.ObjectId;

public class Main {

    public static void main(String[] args) {
        // Obter a conexión á base de datos
        MongoDatabase database = MongoDBConnection.getDatabase();

        if (database == null) {
            System.err.println("Non se puido conectar a MongoDB. Revisa a IP e o servizo.");
            return;
        }

        // Instanciar os DAOs
        PaisDAO paisDAO = new PaisDAO(database);
        PresidenteDAO presidenteDAO = new PresidenteDAO(database);

        try {
            System.out.println("=== INICIANDO PRÁCTICA 2 MONGODB ===\n");

            // --- 1. INSERCIÓN DE DATOS ---
            System.out.println("PASO 1: Inserindo datos...");

            // Primeiro creamos un presidente para ter a súa referencia
            ObjectId idPresi = presidenteDAO.inserirPresidente("Marcelo Rebelo de Sousa", 75, "PSD");

            // Inserimos o país importando o arquivo JSON e pasando o ID do presidente
            // Lembra que 'pais.json' debe estar na raíz do proxecto
            paisDAO.importarDesdeJSON("pais.json", idPresi);


            // --- 2. LECTURA DE DATOS NA DB ---
            System.out.println("\nPASO 2: Lectura inicial de datos...");
            paisDAO.lerTodo();


            // --- 3. MODIFICACIÓN DE DATOS ---
            System.out.println("\nPASO 3: Modificando datos (Cambiando organización)...");
            // Cambiamos a organización de 'Democracia' a 'República Parlamentaria'
            paisDAO.modificarOrganizacion("Portugal", "República Parlamentaria");


            // --- 4. LECTURA DOS DATOS MODIFICADOS ---
            System.out.println("\nPASO 4: Lectura despois da modificación...");
            paisDAO.lerTodo();


            // --- 5. ELIMINACIÓN DOS DATOS ---
            System.out.println("\nPASO 5: Eliminando os datos para limpar a DB...");
            paisDAO.eliminarPorNome("Portugal");


            // Verificación final (debería saír que a colección está baleira)
            System.out.println("\n--- VERIFICACIÓN FINAL ---");
            paisDAO.lerTodo();

        } catch (Exception e) {
            System.err.println("Erro durante a execución: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Pechar a conexión ao rematar
            MongoDBConnection.close();
            System.out.println("\nPrograma finalizado correctamente.");
        }
    }
}