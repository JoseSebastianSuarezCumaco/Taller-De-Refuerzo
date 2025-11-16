package DIECISIETE;

public class Main {

    public static void main(String[] args) {

        Docente d1 = new Docente("Maria Lopez");

        Curso curso = new Curso("Programacion 1", d1);

        curso.agregarEstudiante(new Estudiante("Laura"));
        curso.agregarEstudiante(new Estudiante("Carlos"));
        curso.agregarEstudiante(new Estudiante("Sofia"));

        curso.mostrarEstudiantes();
    }
}
