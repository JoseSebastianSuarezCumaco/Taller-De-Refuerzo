package DIECINUEVE;

public class Main {

    public static void main(String[] args) {

        Personaje p1 = new Personaje("Guerrero", 100, 20);
        Personaje p2 = new Personaje("Mago", 80, 25);

        p1.atacar(p2);
        System.out.println("Vida de " + p2.getNombre() + ": " + p2.getVida());

        p2.atacar(p1);
        System.out.println("Vida de " + p1.getNombre() + ": " + p1.getVida());

        p1.atacar(p2);
        System.out.println("Vida de " + p2.getNombre() + ": " + p2.getVida());
    }
}
