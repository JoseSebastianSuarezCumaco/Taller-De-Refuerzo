import java.util.Scanner;

public class SIETECajero {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double saldo = 0;
        int opcion;

        do {
            System.out.println("\nMenu:");
            System.out.println("1. Depositar");
            System.out.println("2. Retirar");
            System.out.println("3. Consultar saldo");
            System.out.println("4. Salir");
            opcion = scanner.nextInt();

            if (opcion == 1) {
                System.out.println("Cantidad a depositar:");
                double d = scanner.nextDouble();
                saldo += d;
            } 
            else if (opcion == 2) {
                System.out.println("Cantidad a retirar:");
                double r = scanner.nextDouble();
                if (r <= saldo) {
                    saldo -= r;
                } else {
                    System.out.println("Saldo insuficiente");
                }
            } 
            else if (opcion == 3) {
                System.out.println("Saldo actual: " + saldo);
            }

        } while (opcion != 4);

        scanner.close();
    }
}
