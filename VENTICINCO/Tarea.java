package VENTICINCO;

public class Tarea {

    private String nombre;
    private int prioridad;
    private boolean completada;

    public Tarea(String nombre, int prioridad) {
        this.nombre = nombre;
        this.prioridad = prioridad;
        this.completada = false;
    }

    public void completar() {
        completada = true;
    }

    public boolean estaCompletada() {
        return completada;
    }

    public String getNombre() {
        return nombre;
    }
}
