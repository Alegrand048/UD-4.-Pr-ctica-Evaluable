package org.example.connectDB;

import com.mongodb.client.*;

/**
 *
 * Esta clase ...
 *
 * @Author: Alejandro Betanzos Álvarez
 * @Versión: 2026, 01
 */

public class MongoDBConnection {
    private static final String CONNECTION_STRING = "mongodb+srv://abetanzos03_db_user:admin@mongodb.pyjcoc7.mongodb.net/";
    private static final String DATABASE_NAME = "GestionLlaves";
    private static MongoClient mongoClient = null;

    public static MongoDatabase getDatabase() {
        if (mongoClient == null) {
            try {
                mongoClient = MongoClients.create(CONNECTION_STRING);
                System.out.println("Conexión exitosa a MongoDB Atlas.");
            } catch (Exception e) {
                System.err.println("Error al conectar a MongoDB: " + e.getMessage());
            }
        }
        return mongoClient.getDatabase(DATABASE_NAME);
    }
}
