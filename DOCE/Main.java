package DOCE;

public class Main {

    public static void main(String[] args) {

        Vehiculo v1 = new Vehiculo("Toyota", "Corolla");

        System.out.println("Marca: " + v1.getMarca());
        System.out.println("Modelo: " + v1.getModelo());
        System.out.println("Velocidad inicial: " + v1.getVelocidad());

        v1.acelerar(30);
        System.out.println("Velocidad despues de acelerar: " + v1.getVelocidad());

        v1.frenar(10);
        System.out.println("Velocidad despues de frenar: " + v1.getVelocidad());

        v1.frenar(50);
        System.out.println("Velocidad final: " + v1.getVelocidad());
    }
}
