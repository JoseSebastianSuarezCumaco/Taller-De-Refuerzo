package VEINTIDOS;

public class Main {

    public static void main(String[] args) {

        int n = 3;
        int m = 3;

        int caminos = Caminos.contarCaminos(n, m);

        System.out.println("Caminos posibles: " + caminos);
    }
}
