package hilos;

import com.mongodb.client.MongoCollection;
import conexion.ConexionMongo;
import modelo.Vehiculo;
import org.bson.Document;

public class HiloGuardarMongo extends Thread {

    private Vehiculo vehiculo;

    public HiloGuardarMongo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    @Override
    public void run() {
        try {
            MongoCollection<Document> coleccion =
                    ConexionMongo.conectar().getCollection("vehiculos");

            Document doc = new Document("placa", vehiculo.getPlaca())
                    .append("marca", vehiculo.getMarca())
                    .append("modelo", vehiculo.getModelo())
                    .append("color", vehiculo.getColor())
                    .append("anio", vehiculo.getAnio());

            coleccion.insertOne(doc);

            System.out.println("Vehículo guardado en Mongo");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}