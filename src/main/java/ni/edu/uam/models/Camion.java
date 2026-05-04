package ni.edu.uam.models;

public class Camion extends Vehiculo {
    private double capacidadCarga;
    private int numeroEjes;

    public Camion(String marca, String modelo, int anio, double velocidadMaxima,
                  double capacidadCarga, int numeroEjes) {
        super(marca, modelo, anio, velocidadMaxima);
        this.capacidadCarga = capacidadCarga;
        this.numeroEjes = numeroEjes;
    }

    @Override
    public void apagar() {
        encendido = false;
        System.out.println("El camión se apagó después de enfriar el motor.");
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Capacidad de carga: " + capacidadCarga + " toneladas");
        System.out.println("Número de ejes: " + numeroEjes);
    }
}
