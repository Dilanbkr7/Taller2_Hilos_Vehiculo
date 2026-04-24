package conexion;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class ConexionMongo {

    private static final String URI =
            "mongodb+srv://dilanzchi_db_user:UPFUvJUA4QCovzeT@cluster0.13pxoet.mongodb.net/?retryWrites=true&w=majority&appName=Cluster0";

    public static MongoDatabase conectar() {
        try {
            MongoClient cliente = MongoClients.create(URI);
            return cliente.getDatabase("vehiculosDB");
        } catch (Exception e) {
            System.out.println("Error de conexión: " + e.getMessage());
            return null;
        }
    }
}