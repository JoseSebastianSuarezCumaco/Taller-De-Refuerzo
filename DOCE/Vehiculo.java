package DOCE;

public class Vehiculo {

    private String marca;
    private String modelo;
    private int velocidad;

    public Vehiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
        this.velocidad = 0;
    }

    public void acelerar(int cantidad) {
        velocidad += cantidad;
        if (velocidad < 0) {
            velocidad = 0;
        }
    }

    public void frenar(int cantidad) {
        velocidad -= cantidad;
        if (velocidad < 0) {
            velocidad = 0;
        }
    }

    public int getVelocidad() {
        return velocidad;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }
}
