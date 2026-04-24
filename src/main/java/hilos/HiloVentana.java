package hilos;

import vista.VentanaVehiculo;

public class HiloVentana extends Thread {

    @Override
    public void run() {
        VentanaVehiculo ventana = new VentanaVehiculo();
        ventana.setVisible(true);
    }
}