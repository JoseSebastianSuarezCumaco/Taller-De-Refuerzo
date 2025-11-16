package CATORCE;

public class Main {

    public static void main(String[] args) {

        Estudiante e1 = new Estudiante("Laura Gomez", "Ingenieria");

        e1.agregarNota(4.5);
        e1.agregarNota(3.0);
        e1.agregarNota(2.5);

        System.out.println("Nombre: " + e1.getNombre());
        System.out.println("Programa: " + e1.getPrograma());

        double promedio = e1.calcularPromedio();
        System.out.println("Promedio: " + promedio);

        if (e1.aprobo()) {
            System.out.println("El estudiante aprobo");
        } else {
            System.out.println("El estudiante no aprobo");
        }
    }
}
