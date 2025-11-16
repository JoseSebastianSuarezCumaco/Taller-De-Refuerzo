import java.util.Scanner;

public class DIEZValidarContraseña {

    public static boolean esSegura(String c) {
        if (c.length() < 8) {
            return false;
        }

        boolean may = false;
        boolean min = false;
        boolean num = false;

        for (char ch : c.toCharArray()) {
            if (Character.isUpperCase(ch)) {
                may = true;
            }
            if (Character.isLowerCase(ch)) {
                min = true;
            }
            if (Character.isDigit(ch)) {
                num = true;
            }
        }

        return may && min && num;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese la contraseña:");
        String c = scanner.nextLine();

        if (esSegura(c)) {
            System.out.println("Contraseña valida");
        } else {
            System.out.println("Contraseña NO valida");
        }

        scanner.close();
    }
}
