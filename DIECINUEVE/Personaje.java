package DIECINUEVE;

public class Personaje {

    private String nombre;
    private int vida;
    private int poder;

    public Personaje(String nombre, int vida, int poder) {
        this.nombre = nombre;
        this.vida = vida;
        this.poder = poder;
    }

    public void atacar(Personaje enemigo) {
        System.out.println(nombre + " ataca a " + enemigo.nombre);
        enemigo.recibirDanio(poder);
    }

    private void recibirDanio(int danio) {
        vida -= danio;
        if (vida < 0) vida = 0;
    }

    public int getVida() {
        return vida;
    }

    public String getNombre() {
        return nombre;
    }
}
