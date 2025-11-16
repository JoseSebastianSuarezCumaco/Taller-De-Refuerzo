package VEINTIDOS;

public class Caminos {

    public static int contarCaminos(int n, int m) {

        if (n == 1 || m == 1) return 1;

        return contarCaminos(n - 1, m) + contarCaminos(n, m - 1);
    }
}
