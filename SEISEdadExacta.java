import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class SEISEdadExacta {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese dia de nacimiento:");
        int dia = scanner.nextInt();

        System.out.println("Ingrese mes de nacimiento:");
        int mes = scanner.nextInt();

        System.out.println("Ingrese año de nacimiento:");
        int ano = scanner.nextInt();

        LocalDate nacimiento = LocalDate.of(ano, mes, dia);
        LocalDate hoy = LocalDate.now();

        Period edad = Period.between(nacimiento, hoy);

        System.out.println("Edad exacta:");
        System.out.println("Años: " + edad.getYears());
        System.out.println("Meses: " + edad.getMonths());
        System.out.println("Dias: " + edad.getDays());

        scanner.close();
    }
}

