package Ejercicio3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.ConnectException;
import java.net.Socket;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import java.util.Set;

public class ClienteCalculadoraTCP {
    private static final String HOST = "localhost";
    private static final int PUERTO = 6000;
    private static final Set<String> OPERACIONES_VALIDAS = Set.of("SUMA", "RESTA", "MULT", "DIV");

    public static void main(String[] args) {
        try (Socket socket = new Socket(HOST, PUERTO);
             BufferedReader in = new BufferedReader(
                     new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
             PrintWriter out = new PrintWriter(
                     new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true);
             Scanner teclado = new Scanner(System.in, StandardCharsets.UTF_8)) {

            System.out.println("Conectado a " + HOST + ":" + PUERTO);

            while (true) {
                System.out.print("Operación (SUMA, RESTA, MULT, DIV NUM1 NUM2 | FIN): ");
                if (!teclado.hasNextLine()) {
                    break;
                }
                String entrada = teclado.nextLine().trim();

                if (entrada.isEmpty()) {
                    System.out.println("Operación vacía.");
                    continue;
                }
                if (!entrada.equalsIgnoreCase("FIN") && !esOperacionValida(entrada)) {
                    System.out.println("Formato no válido. Ejemplo: SUMA 10 5");
                    continue;
                }

                out.println(entrada);
                String respuesta = in.readLine();
                if (respuesta == null) {
                    System.err.println("El servidor ha cerrado la conexión.");
                    break;
                }
                System.out.println("Servidor: " + respuesta);

                if (entrada.equalsIgnoreCase("FIN")) {
                    break;
                }
            }
        } catch (UnknownHostException e) {
            System.err.println("Host desconocido: " + HOST);
        } catch (ConnectException e) {
            System.err.println("No se pudo conectar con el servidor en " + HOST + ":" + PUERTO);
        } catch (IOException e) {
            System.err.println("Error de comunicación: " + e.getMessage());
        }
    }

    private static boolean esOperacionValida(String entrada) {
        String[] partes = entrada.split("\\s+");
        if (partes.length != 3 || !OPERACIONES_VALIDAS.contains(partes[0].toUpperCase())) {
            return false;
        }
        try {
            Double.parseDouble(partes[1]);
            Double.parseDouble(partes[2]);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
