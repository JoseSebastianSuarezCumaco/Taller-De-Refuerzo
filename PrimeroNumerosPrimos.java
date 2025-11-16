import java.util.Scanner;

public class PrimeroNumerosPrimos {

    public static boolean esPrimo(int numero) {
        if (numero <= 1) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(numero); i++) {
            if (numero % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese el numero de inicio:");
        int inicio = scanner.nextInt();

        System.out.println("Ingrese el numero final:");
        int fin = scanner.nextInt();

        System.out.println("Numeros primos en el rango:");

        for (int num = inicio; num <= fin; num++) {
            if (esPrimo(num)) {
                System.out.println(num);
            }
        }

        scanner.close();
    }
}
