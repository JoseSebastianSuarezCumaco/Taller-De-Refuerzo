package VENTICINCO;

import java.util.ArrayList;

public class Planificador {

    private ArrayList<Tarea> tareas;

    public Planificador() {
        tareas = new ArrayList<>();
    }

    public void agregarTarea(Tarea t) {
        tareas.add(t);
    }

    public void completarTarea(String nombre) {
        for (Tarea t : tareas) {
            if (t.getNombre().equalsIgnoreCase(nombre)) {
                t.completar();
            }
        }
    }

    public void listarPendientes() {
        System.out.println("Tareas pendientes:");
        for (Tarea t : tareas) {
            if (!t.estaCompletada()) {
                System.out.println("- " + t.getNombre());
            }
        }
    }

    public void listarCompletadas() {
        System.out.println("Tareas completadas:");
        for (Tarea t : tareas) {
            if (t.estaCompletada()) {
                System.out.println("- " + t.getNombre());
            }
        }
    }
}
