package concesionariosemaforo;

import java.util.concurrent.Semaphore;

public class cliente extends Thread {

    // cliente
    private String nombreCliente;

    // controla el acceso a los vehículos
    private Semaphore semaforoVehiculos;

    // vehículo asignado
    private int numeroVehiculo;

    /**
     creacion clase cliente
     */
    public cliente(String nombreCliente, Semaphore semaforoVehiculos, int numeroVehiculo) {
        this.nombreCliente = nombreCliente;
        this.semaforoVehiculos = semaforoVehiculos;
        this.numeroVehiculo = numeroVehiculo;
    }

    @Override
    public void run() {
        try {
            // solicita acceso a un vehículo
            semaforoVehiculos.acquire();

            System.out.println(nombreCliente 
                    + " ... probando vehiculo ... " 
                    + numeroVehiculo);

            // simula el tiempo de prueba del vehículo
            Thread.sleep(2000);

            System.out.println(nombreCliente 
                    + " ... termino de probar el vehiculo ... " 
                    + numeroVehiculo);

            // libera el vehículo
            semaforoVehiculos.release();

        } catch (InterruptedException e) {
            System.out.println("Error en el hilo del cliente " + nombreCliente);
        }
    }
}
