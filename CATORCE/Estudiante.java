package CATORCE;

import java.util.ArrayList;

public class Estudiante {

    private String nombre;
    private String programa;
    private ArrayList<Double> calificaciones;

    public Estudiante(String nombre, String programa) {
        this.nombre = nombre;
        this.programa = programa;
        this.calificaciones = new ArrayList<>();
    }

    public void agregarNota(double nota) {
        calificaciones.add(nota);
    }

    public double calcularPromedio() {
        double suma = 0;
        for (double n : calificaciones) {
            suma += n;
        }
        if (calificaciones.size() == 0) return 0;
        return suma / calificaciones.size();
    }

    public boolean aprobo() {
        return calcularPromedio() >= 3.0;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPrograma() {
        return programa;
    }
}
