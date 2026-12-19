package main;

import clases.EProtocols;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

final class Consola {
    private final Scanner entrada;
    final PrintStream salida;

    Consola() {
        this(System.console() == null ? new Scanner(System.in, StandardCharsets.UTF_8)
                : new Scanner(System.console().reader()),
             System.console() == null ? new PrintStream(System.out, true, StandardCharsets.UTF_8) : System.out);
    }

    Consola(Scanner entrada, PrintStream salida) {
        this.entrada = entrada;
        this.salida = salida;
    }

    String texto(String pregunta) {
        while (true) {
            salida.println(pregunta);
            String respuesta = entrada.nextLine().strip();
            if (!respuesta.isEmpty()) return respuesta;
            salida.println("Escribe un valor.");
        }
    }

    int entero(String pregunta, int minimo, int maximo) {
        while (true) {
            String valor = texto(pregunta);
            try {
                int numero = Integer.parseInt(valor);
                if (numero >= minimo && numero <= maximo) return numero;
            } catch (NumberFormatException ex) {
                // La misma indicación sirve para texto, decimales y números fuera de rango.
            }
            salida.printf("Escribe un entero entre %d y %d.%n", minimo, maximo);
        }
    }

    double complejidad() {
        while (true) {
            String valor = texto("Complejidad (0 o más):").replace(',', '.');
            if (valor.matches("[0-9]+(?:\\.[0-9]+)?")) {
                double numero = Double.parseDouble(valor);
                if (Double.isFinite(numero)) return numero;
            }
            salida.println("Escribe un número no negativo, por ejemplo 12,5.");
        }
    }

    boolean confirmar(String pregunta) {
        while (true) {
            switch (texto(pregunta + " (sí/no)").toLowerCase(Locale.ROOT)) {
                case "sí", "si", "s" -> { return true; }
                case "no", "n" -> { return false; }
                default -> salida.println("Responde sí o no.");
            }
        }
    }

    ArrayList<String> permisos() {
        int cantidad = entero("Número de permisos (0 a 100):", 0, 100);
        var permisos = new ArrayList<String>(cantidad);
        for (int i = 1; i <= cantidad; i++) {
            permisos.add(texto("Permiso " + i + ":"));
        }
        return permisos;
    }

    EProtocols protocolo() {
        String pregunta = "Protocolo " + Arrays.toString(EProtocols.values()) + ":";
        while (true) {
            String valor = texto(pregunta).toUpperCase(Locale.ROOT);
            try {
                return EProtocols.valueOf(valor);
            } catch (IllegalArgumentException ex) {
                salida.println("Elige un protocolo de la lista.");
            }
        }
    }
}
