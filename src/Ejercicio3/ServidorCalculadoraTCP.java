package Ejercicio3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.BindException;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class ServidorCalculadoraTCP {
    private static final int PUERTO = 6000;

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PUERTO)) {
            System.out.println("[SERVIDOR] Escuchando en el puerto " + PUERTO + "...");

            while (true) {
                try (Socket cliente = serverSocket.accept();
                     BufferedReader in = new BufferedReader(
                             new InputStreamReader(cliente.getInputStream(), StandardCharsets.UTF_8));
                     PrintWriter out = new PrintWriter(
                             new OutputStreamWriter(cliente.getOutputStream(), StandardCharsets.UTF_8), true)) {

                    System.out.println("[SERVIDOR] Cliente conectado desde "
                            + cliente.getInetAddress().getHostAddress());

                    String linea;
                    while ((linea = in.readLine()) != null) {
                        linea = linea.trim();
                        System.out.println("[SERVIDOR] Recibido: " + linea);

                        if (linea.equalsIgnoreCase("FIN")) {
                            out.println("BYE");
                            break;
                        }
                        out.println(calcular(linea));
                    }
                    System.out.println("[SERVIDOR] Cliente desconectado.");
                } catch (IOException e) {
                    System.err.println("[SERVIDOR] Error de E/S con el cliente: " + e.getMessage());
                }
            }
        } catch (BindException e) {
            System.err.println("[SERVIDOR] El puerto " + PUERTO + " ya está ocupado.");
        } catch (IOException e) {
            System.err.println("[SERVIDOR] Error en el servidor: " + e.getMessage());
        }
    }

    private static String calcular(String peticion) {
        String[] partes = peticion.split("\\s+");
        if (partes.length != 3) {
            return "ERROR: Formato incorrecto (OPERACION NUM1 NUM2)";
        }

        double num1;
        double num2;
        try {
            num1 = Double.parseDouble(partes[1]);
            num2 = Double.parseDouble(partes[2]);
        } catch (NumberFormatException e) {
            return "ERROR: Los operandos deben ser numéricos";
        }

        switch (partes[0].toUpperCase()) {
            case "SUMA":
                return (""+(num1 + num2));
            case "RESTA":
                return (""+(num1 - num2));
            case "MULT":
                return (""+(num1 * num2));
            case "DIV":
                if (num2 == 0) {
                    return "ERROR: División por cero";
                }
                return (""+(num1 / num2));
            default:
                return "ERROR: Operación desconocida (SUMA, RESTA, MULT, DIV)";
        }
    }
}

