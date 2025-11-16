package DIECIOCHO;

public class Main {

    public static void main(String[] args) {

        Figura f1 = new Cuadrado(4);
        Figura f2 = new Circulo(3);
        Figura f3 = new Triangulo(5, 2);

        System.out.println("Area del cuadrado: " + f1.calcularArea());
        System.out.println("Area del circulo: " + f2.calcularArea());
        System.out.println("Area del triangulo: " + f3.calcularArea());
    }
}
