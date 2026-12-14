package Ejercicio2;

public class CuentaBancaria {

    private double saldo = 1000.0;

    public synchronized void ingresar(double cantidad) {
        saldo += cantidad;
        System.out.printf("%s ingresa %.2f € | Saldo actual: %.2f €%n",
                Thread.currentThread().getName(), cantidad, saldo);
    }

    public synchronized void retirar(double cantidad) {
        if (cantidad > saldo) {
            System.out.printf("Saldo insuficiente para %s (intento de retirar %.2f €)%n",
                    Thread.currentThread().getName(), cantidad);
            return;
        }
        saldo -= cantidad;
        System.out.printf("%s retira %.2f € | Saldo actual: %.2f €%n",
                Thread.currentThread().getName(), cantidad, saldo);
    }

    public synchronized double getSaldo() {
        return saldo;
    }
}

