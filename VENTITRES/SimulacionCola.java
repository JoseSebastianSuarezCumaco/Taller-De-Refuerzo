package VENTITRES;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;

public class SimulacionCola {

    private Queue<Cliente> cola;

    public SimulacionCola() {
        cola = new LinkedList<>();
    }

    public void agregarClientes(int cantidad) {
        Random r = new Random();
        for (int i = 0; i < cantidad; i++) {
            int tiempo = r.nextInt(10) + 1; 
            cola.add(new Cliente(tiempo));
        }
    }

    public void procesarCola() {
        int total = 0;
        int clientes = cola.size();

        while (!cola.isEmpty()) {
            Cliente c = cola.poll();
            total += c.getTiempoAtencion();
        }

        System.out.println("Tiempo total: " + total);
        System.out.println("Tiempo promedio: " + (total / clientes));
    }
}
