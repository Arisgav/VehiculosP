package ni.edu.uam.models;

public class Motocicleta extends Vehiculo {
    private int cilindrada;
    private String tipo;

    public Motocicleta(String marca, String modelo, int anio, double velocidadMaxima,
                       int cilindrada, String tipo) {
        super(marca, modelo, anio, velocidadMaxima);
        this.cilindrada = cilindrada;
        this.tipo = tipo;
    }

    @Override
    public void encender() {
        encendido = true;
        System.out.println("La motocicleta se encendió con arranque eléctrico.");
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Cilindrada: " + cilindrada + " cc");
        System.out.println("Tipo: " + tipo);
    }
}
