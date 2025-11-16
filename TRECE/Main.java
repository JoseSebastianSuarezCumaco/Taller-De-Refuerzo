package TRECE;

public class Main {

    public static void main(String[] args) {

        CuentaBancaria cuenta = new CuentaBancaria("Juan Perez", "001-12345", 50000);

        System.out.println("Titular: " + cuenta.getTitular());
        System.out.println("Cuenta: " + cuenta.getNumeroCuenta());

        cuenta.mostrarSaldo();

        cuenta.depositar(20000);
        cuenta.mostrarSaldo();

        cuenta.retirar(10000);
        cuenta.mostrarSaldo();

        cuenta.retirar(80000); // prueba de saldo insuficiente
        cuenta.mostrarSaldo();
    }
}
