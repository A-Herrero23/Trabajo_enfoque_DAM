package concesionariosemaforo;

import java.util.concurrent.Semaphore;


public class concesionario {

    public static void main(String[] args) {

        // se crea un semaforo con 4 permisos
        Semaphore semaforoVehiculos = new Semaphore(4);

        //  9 clientes (9 hilos)
        for (int i = 1; i <= 9; i++) {

            cliente cliente = new cliente(
                    "Cliente " + i,
                    semaforoVehiculos,
                    (i % 4) + 1
            );

           
            cliente.start();
        }
    }
}
