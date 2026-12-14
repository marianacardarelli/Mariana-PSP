package Ejercicio2;

public class Banco {
    private static final int NUM_CLIENTES = 4;

    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria();
        Thread[] clientes = new Thread[NUM_CLIENTES];

        for (int i = 0; i < NUM_CLIENTES; i++) {
            clientes[i] = new Thread(new ClienteBanco(cuenta), "Cliente-" + (i + 1));
            clientes[i].start();
        }

        for (Thread cliente : clientes) {
            try {
                cliente.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        System.out.printf("Operaciones finalizadas. Saldo final: %.2f €%n", cuenta.getSaldo());
    }
}


