package VEINTE;

public class Main {

    public static void main(String[] args) {

        Reloj r = new Reloj(23, 59, 55);

        for (int i = 0; i < 10; i++) {
            r.agregarSegundo();
            r.mostrarHora();
        }
    }
}
