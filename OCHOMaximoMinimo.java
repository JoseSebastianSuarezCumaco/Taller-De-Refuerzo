import java.util.Scanner;

public class OCHOMaximoMinimo {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese la cantidad de numeros:");
        int n = scanner.nextInt();

        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            System.out.println("Ingrese un numero:");
            int num = scanner.nextInt();

            if (num > max) {
                max = num;
            }
            if (num < min) {
                min = num;
            }
        }

        System.out.println("Maximo: " + max);
        System.out.println("Minimo: " + min);

        scanner.close();
    }
}
