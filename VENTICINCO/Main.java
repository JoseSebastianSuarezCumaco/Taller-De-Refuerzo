package VENTICINCO;

public class Main {

    public static void main(String[] args) {

        Planificador plan = new Planificador();

        plan.agregarTarea(new Tarea("Estudiar", 1));
        plan.agregarTarea(new Tarea("Hacer ejercicio", 2));
        plan.agregarTarea(new Tarea("Leer", 3));

        plan.completarTarea("Leer");

        plan.listarPendientes();
        plan.listarCompletadas();
    }
}
