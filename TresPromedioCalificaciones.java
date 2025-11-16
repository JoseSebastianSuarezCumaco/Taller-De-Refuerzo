import java.util.Scanner;

public class TresPromedioCalificaciones {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese la cantidad de estudiantes:");
        int cantidad = scanner.nextInt();

        double[] notas = new double[cantidad];
        double suma = 0;

        for (int i = 0; i < cantidad; i++) {
            System.out.println("Ingrese la nota del estudiante " + (i + 1) + ":");
            notas[i] = scanner.nextDouble();
            suma += notas[i];
        }

        double promedio = suma / cantidad;
        System.out.println("Promedio general: " + promedio);

        int superiores = 0;
        for (int i = 0; i < cantidad; i++) {
            if (notas[i] > promedio) {
                superiores++;
            }
        }

        System.out.println("Estudiantes por encima del promedio: " + superiores);

        scanner.close();
    }
}
