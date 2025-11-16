import java.util.Scanner;

public class NUEVEContarPalabras {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese una oracion:");
        scanner.nextLine(); // Limpieza
        String oracion = scanner.nextLine();

        String[] palabras = oracion.trim().split("\\s+");
        int cantidad = palabras.length;

        int sumaLetras = 0;
        for (String p : palabras) {
            sumaLetras += p.length();
        }

        double promedio = (double) sumaLetras / cantidad;

        System.out.println("Cantidad de palabras: " + cantidad);
        System.out.println("Longitud promedio: " + promedio);

        scanner.close();
    }
}
