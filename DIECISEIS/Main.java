package DIECISEIS;

public class Main {

    public static void main(String[] args) {

        Inventario inv = new Inventario();

        Producto p1 = new Producto("Manzana", 500, 30);
        Producto p2 = new Producto("Leche", 3500, 10);
        Producto p3 = new Producto("Pan", 300, 50);

        inv.agregarProducto(p1);
        inv.agregarProducto(p2);
        inv.agregarProducto(p3);

        Producto buscado = inv.buscarProducto("Leche");

        if (buscado != null) {
            System.out.println("Producto encontrado: " + buscado.getNombre());
            System.out.println("Precio: " + buscado.getPrecio());
            System.out.println("Cantidad: " + buscado.getCantidad());
        } else {
            System.out.println("Producto no encontrado");
        }

        System.out.println("Valor total del inventario: " + inv.calcularValorTotal());
    }
}
