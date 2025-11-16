package DIECISIETE;

import java.util.ArrayList;

public class Curso {

    private String nombreCurso;
    private Docente docente;
    private ArrayList<Estudiante> estudiantes;

    public Curso(String nombreCurso, Docente docente) {
        this.nombreCurso = nombreCurso;
        this.docente = docente;
        this.estudiantes = new ArrayList<>();
    }

    public void agregarEstudiante(Estudiante e) {
        estudiantes.add(e);
    }

    public void mostrarEstudiantes() {
        System.out.println("Curso: " + nombreCurso);
        System.out.println("Docente: " + docente.getNombre());
        System.out.println("Listado de estudiantes:");

        for (Estudiante e : estudiantes) {
            System.out.println("- " + e.getNombre());
        }
    }
}
