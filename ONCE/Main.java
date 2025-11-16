package ONCE;

public class Main {

    public static void main(String[] args) {

        Persona p1 = new Persona("Carlos", 20, "12345678");

        System.out.println("Nombre: " + p1.getNombre());
        System.out.println("Edad: " + p1.getEdad());
        System.out.println("Documento: " + p1.getDocumento());

        if (p1.esMayorDeEdad()) {
            System.out.println("Es mayor de edad");
        } else {
            System.out.println("No es mayor de edad");
        }
    }
}
