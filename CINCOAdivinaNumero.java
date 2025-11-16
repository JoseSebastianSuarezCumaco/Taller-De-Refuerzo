import java.util.Random;
import java.util.Scanner;

public class CINCOAdivinaNumero {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int secreto = random.nextInt(50) + 1;
        int intento = 0;

        System.out.println("Adivina el numero entre 1 y 50:");

        while (intento != secreto) {
            intento = scanner.nextInt();

            if (intento < secreto) {
                System.out.println("Mas alto");
            } else if (intento > secreto) {
                System.out.println("Mas bajo");
            } else {
                System.out.println("Correcto, adivinaste!");
            }
        }

        scanner.close();
    }
}
