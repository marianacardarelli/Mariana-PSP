package Ejercicio1;

public class CarreraRelevos {
    public static void main(String[] args) {
        Testigo testigo = new Testigo();
        Corredor corredor3 = new Corredor(3, testigo);
        Corredor corredor2 = new Corredor(2, testigo);
        Corredor corredor1 = new Corredor(1, testigo);

        corredor1.start();
        corredor2.start();
        corredor3.start();

        try {
            corredor1.join();
            corredor2.join();
            corredor3.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Carrera finalizada.");
    }
}

