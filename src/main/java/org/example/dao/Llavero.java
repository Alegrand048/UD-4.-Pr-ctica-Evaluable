package org.example.dao;

import org.example.connectDB.MongoDBConnection;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import org.bson.Document;
import java.util.Arrays;

/**
 *
 * Esta clase ...
 *
 * @Author: Alejandro Betanzos Álvarez
 * @Versión: 2026, 01
 */

public class Llavero {
    private final MongoDatabase db;
    private final MongoCollection<Document> coleccionLlaves;
    private final MongoCollection<Document> coleccionPrestamos;

    public Llavero() {
        this.db = MongoDBConnection.getDatabase();
        this.coleccionLlaves = db.getCollection("llaves");
        this.coleccionPrestamos = db.getCollection("prestamos");
    }

    public void insertarDatosIniciales() {
        // Limpiar datos anteriores
        coleccionLlaves.deleteMany(new Document());
        coleccionPrestamos.deleteMany(new Document());

        Document llave1 = new Document("idLlave", "LL-001")
                .append("zona", "Almacen")
                .append("copiaNumero", 1)
                .append("disponible", false)
                .append("permisos", Arrays.asList("Admin", "Almacen"));

        Document llave2 = new Document("idLlave", "LL-002")
                .append("zona", "Oficina Principal")
                .append("copiaNumero", 1)
                .append("disponible", true)
                .append("permisos", Arrays.asList("Recepcion"));

        Document llave3 = new Document("idLlave", "LL-003")
                .append("zona", "Almacen")
                .append("copiaNumero", 2)
                .append("disponible", true)
                .append("permisos", Arrays.asList("Almacen"));

        coleccionLlaves.insertOne(llave1);
        coleccionLlaves.insertOne(llave2);
        coleccionLlaves.insertOne(llave3);

        Document prestamo1 = new Document("idLlave", "LL-001")
                .append("empleado", "Juan Pérez")
                .append("fechaSalida", new java.util.Date())
                .append("devuelta", false);

        coleccionPrestamos.insertOne(prestamo1);

        System.out.println("¡Datos iniciales insertados con éxito!");
    }

    public void mostrarLlavesPrestadas() {
        System.out.println("\n=== LISTADO DE LLAVES Y SU ESTADO DE PRÉSTAMO ===");

        for (Document prestamo : coleccionPrestamos.find()) {
            String idBusqueda = prestamo.getString("idLlave");
            Document llave = coleccionLlaves.find(Filters.eq("idLlave", idBusqueda)).first();

            if (llave != null) {
                System.out.println("-------------------------------------------");
                System.out.printf("CÓDIGO: %s | ZONA: %s\n", idBusqueda, llave.getString("zona"));
                System.out.printf("POSEEDOR ACTUAL: %s\n", prestamo.getString("empleado"));
                System.out.printf("FECHA DE SALIDA: %s\n", prestamo.get("fechaSalida").toString());
                System.out.println("-------------------------------------------");
            }
        }
    }

    public void mostrarTodasLasLlaves() {
        System.out.println("\n=== LISTADO COMPLETO DE LLAVES ===");
        for (Document llave : coleccionLlaves.find()) {
            System.out.println("ID: " + llave.getString("idLlave") +
                    " | ZONA: " + llave.getString("zona") +
                    " | DISPONIBLE: " + (llave.getBoolean("disponible") ? "SÍ" : "NO"));
        }
    }

    public void buscarLlavesPorZona(String zona) {
        System.out.println("\n=== BÚSQUEDA DE LLAVES EN ZONA: " + zona + " ===");
        for (Document llave : coleccionLlaves.find(Filters.regex("zona", zona, "i"))) {
            System.out.println("ID: " + llave.getString("idLlave") +
                    " | ZONA: " + llave.getString("zona") +
                    " | DISPONIBLE: " + (llave.getBoolean("disponible") ? "SÍ" : "NO"));
        }
    }
}
