import models.CuentaBancaria;

public class main {

    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria("Francisco Sanchez", 1000);
        cuenta.depositar(400);
        cuenta.retirar(150);
        cuenta.retirar(960); // Caso invalido
    }
}
