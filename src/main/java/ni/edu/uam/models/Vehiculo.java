package ni.edu.uam.models;

public abstract class Vehiculo {
    protected String marca;
    protected String modelo;
    protected int anio;
    protected double velocidadMaxima;
    protected boolean encendido;

    public Vehiculo(String marca, String modelo, int anio, double velocidadMaxima) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.velocidadMaxima = velocidadMaxima;
        this.encendido = false;
    }

    public void encender() {
        encendido = true;
        System.out.println("El vehículo ha sido encendido.");
    }

    public void apagar() {
        encendido = false;
        System.out.println("El vehículo ha sido apagado.");
    }

    public void mostrarInformacion() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Año: " + anio);
        System.out.println("Velocidad máxima: " + velocidadMaxima + " km/h");
    }
}