package VENTITRES;

public class Main {

    public static void main(String[] args) {

        SimulacionCola sim = new SimulacionCola();

        sim.agregarClientes(5);
        sim.procesarCola();
    }
}
