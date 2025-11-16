package VENTICUATRO;

import java.util.Scanner;

public class Ahorcado {

    private String palabra;
    private char[] progreso;
    private int intentos;

    public Ahorcado(String palabra) {
        this.palabra = palabra;
        this.intentos = 5;
        this.progreso = new char[palabra.length()];

        for (int i = 0; i < progreso.length; i++) {
            progreso[i] = '_';
        }
    }

    public void jugar() {
        Scanner sc = new Scanner(System.in);

        while (intentos > 0) {
            System.out.println("Palabra: " + new String(progreso));
            System.out.print("Ingrese una letra: ");
            char letra = sc.next().charAt(0);

            boolean acierto = false;

            for (int i = 0; i < palabra.length(); i++) {
                if (palabra.charAt(i) == letra) {
                    progreso[i] = letra;
                    acierto = true;
                }
            }

            if (!acierto) intentos--;

            if (new String(progreso).equals(palabra)) {
                System.out.println("Ganaste!");
                return;
            }
        }

        System.out.println("Perdiste. La palabra era: " + palabra);
    }
}
