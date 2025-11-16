package VENTIUNO;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el primer numero: ");
        int a = sc.nextInt();

        System.out.print("Ingrese el segundo numero: ");
        int b = sc.nextInt();

        if (NumerosAmigos.sonAmigos(a, b)) {
            System.out.println("Son numeros amigos");
        } else {
            System.out.println("No son amigos");
        }

        sc.close();
    }
}
