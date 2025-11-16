import java.util.Scanner;

public class DosFibonacci {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese la cantidad de numeros a generar:");
        int n = scanner.nextInt();

        int a = 0;
        int b = 1;

        System.out.println("Serie de Fibonacci:");

        for (int i = 0; i < n; i++) {
            System.out.print(a + " ");
            int siguiente = a + b;
            a = b;
            b = siguiente;
        }

        scanner.close();
    }
}
