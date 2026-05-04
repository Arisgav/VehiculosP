package ni.edu.uam;

import ni.edu.uam.models.Automovil;
import ni.edu.uam.models.Camion;
import ni.edu.uam.models.Motocicleta;
import ni.edu.uam.models.Vehiculo;

public class Main {
    public static void main(String[] args) {

        Vehiculo auto = new Automovil("Toyota", "Corolla", 2020, 180, 4, "Gasolina");
        Vehiculo moto = new Motocicleta("Yamaha", "R3", 2021, 190, 321, "Deportiva");
        Vehiculo camion = new Camion("Volvo", "FH", 2019, 120, 20, 3);

        System.out.println("=== Automóvil ===");
        auto.encender();
        auto.mostrarInformacion();
        auto.apagar();

        System.out.println("\n=== Motocicleta ===");
        moto.encender();
        moto.mostrarInformacion();
        moto.apagar();

        System.out.println("\n=== Camión ===");
        camion.encender();
        camion.mostrarInformacion();
        camion.apagar();
    }
}