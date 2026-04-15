
package main;

// Archivo: CuentaBancaria.java
public class Main {
    private double saldo; // Usamos 'private' para proteger el acceso directo

    public Main(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    // Método para depositar dinero
    public void depositar(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
            System.out.println("Depósito exitoso. Nuevo saldo: $" + saldo);
        }
    }

    // Método para retirar dinero
    public void retirar(double cantidad) {
        if (cantidad > 0 && cantidad <= saldo) {
            saldo -= cantidad;
            System.out.println("Retiro exitoso. Nuevo saldo: $" + saldo);
        } else {
            System.out.println("Fondos insuficientes o cantidad no válida.");
        }
    }
    
    // Método para consultar el saldo
    public double getSaldo() {
        return saldo;
    }

    public static void main(String[] args) {
       Main miCuenta = new Main(1000.0);
        System.out.println("Saldo inicial: $" + miCuenta.getSaldo());

        miCuenta.depositar(500.0);
        miCuenta.retirar(200.0);
        miCuenta.retirar(1500.0); // Esto no debería ser posible
    }
}

