package Ejercicio2;
public class ClienteBanco implements Runnable {
    private final CuentaBancaria cuenta;

    public ClienteBanco(CuentaBancaria cuenta) {
        this.cuenta = cuenta;
    }

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            int cantidad = (int) (Math.random() * 301) + 100;

            if (Math.random() < 0.5) {
                cuenta.ingresar(cantidad);
            } else {
                cuenta.retirar(cantidad);
            }

            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
