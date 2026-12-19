package main;

import clases.AppMobile;
import clases.AppWeb;
import clases.EProtocols;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;
import java.util.function.Consumer;

import static java.nio.charset.StandardCharsets.UTF_8;

public class Pruebas {
    public static void main(String[] args) {
        puntuacion();
        movil();
        web();
        iot();
        entradasInvalidas();
        salida();
        ordenarPermisos();
        System.out.println("7 grupos de pruebas superados.");
    }

    private static void puntuacion() {
        var app = new AppWeb("Java", false, 50, 80, 3001, "Spring", "HTML");
        comprobar(app.calcularCalidad(0) == 100 && app.calcularCalidad(10) == 100, "Tramo 1");
        comprobar(app.calcularCalidad(10.5) == 90 && app.calcularCalidad(20) == 90, "Tramo 2");
        comprobar(app.calcularCalidad(20.1) == 70 && app.calcularCalidad(50) == 70, "Tramo 3");
        comprobar(app.calcularCalidad(51) == 50, "Tramo 4");
        app.setCasosTest(3000);
        comprobar(app.calcularCalidad(49.9) == 70, "Sin ajuste por debajo de 50");
        comprobar(app.calcularCalidad(50) == 50 && app.calcularCalidad(51) == 30, "Ajuste por pruebas");
    }

    private static void movil() {
        String salida = sesion(Aplicacion::ejecutar,
                "1", "Kotlin", "no", "320", "12,5", "42", "2", "Cámara", "Archivos locales", "SÍ",
                "1", "Dart", "s", "100", "9", "2", "0", "n", "4");
        contiene(salida, "Tecnología: Nativa", "Permisos: Cámara, Archivos locales", "Base de datos: No",
                "Líneas de código: 320", "Complejidad: 12.5", "Casos de prueba: 42", "Calidad: 90/100",
                "Tecnología: Híbrida", "Permisos: Ninguno", "Base de datos: Sí", "Calidad: 100/100");
        var permisos = new String[]{"GPS"};
        var app = new AppMobile(permisos, "Dart", false, 9, 100, 2, true);
        permisos[0] = "Otro";
        app.getPermisos()[0] = "Otro";
        comprobar(app.getPermisos()[0].equals("GPS"), "El array de permisos se comparte");
    }

    private static void web() {
        String salida = sesion(Aplicacion::ejecutar,
                "2", "Visual Basic", "no", "123", "50.5", "3000", "Vue 3", "Spring Boot", "4");
        contiene(salida, "Aplicación web", "Lenguaje: Visual Basic", "Frontend: Vue 3", "Backend: Spring Boot",
                "Base de datos: No", "Calidad: 30/100");
        comprobar(!salida.contains("Base de datos: Sí"), "La respuesta negativa se ha sobrescrito");
    }

    private static void iot() {
        for (EProtocols protocolo : EProtocols.values()) {
            String salida = sesion(Aplicacion::ejecutar, "3", "C", "sí", "10", "20", "0",
                    "no", "SI", "inexistente", protocolo.name().toLowerCase(java.util.Locale.ROOT), "4");
            contiene(salida, "Elige un protocolo", "Interfaz gráfica: No", "Wi-Fi: Sí", "Protocolo: " + protocolo);
        }
        contiene(sesion(Aplicacion::ejecutar, "3", "C", "n", "0", "0", "0", "s", "n", "mqtt", "4"),
                "Interfaz gráfica: Sí", "Wi-Fi: No", "Protocolo: MQTT");
    }

    private static void entradasInvalidas() {
        String salida = sesion(Aplicacion::ejecutar, "texto", "0", "5", "1", "   ", "Java", "sin", "no",
                "-1", "2147483648", "25", "NaN", "Infinity", "-1", "0.5", "1.5", "0", "-1", "101", "1",
                "Cámara", "si", "4");
        contiene(salida, "Escribe un valor.", "Responde sí o no.", "Líneas de código: 25", "Complejidad: 0.5",
                "Casos de prueba: 0", "Permisos: Cámara", "Calidad: 100/100");
    }

    private static void salida() {
        String inmediata = sesion(Aplicacion::ejecutar, "4");
        comprobar(!inmediata.contains("Lenguaje"), "Salir no debe pedir datos");
        String parcial = sesion(Aplicacion::ejecutar, "2", "Java", "sí");
        contiene(parcial, "Entrada finalizada.");
        comprobar(!parcial.contains("Calidad:"), "No debe imprimirse una ficha incompleta");
    }

    private static void ordenarPermisos() {
        String salida = sesion(MainArrayList::ejecutar, "3", "GPS", "Archivos locales", "Cámara");
        comprobar(salida.endsWith("Archivos locales\nCámara\nGPS\n"), "Orden de permisos incorrecto");
        contiene(sesion(MainArrayList::ejecutar, "1"), "Entrada finalizada.");
    }

    private static String sesion(Consumer<Consola> programa, String... respuestas) {
        var datos = new ByteArrayOutputStream();
        try (var entrada = new Scanner(String.join("\n", respuestas) + "\n");
             var salida = new PrintStream(datos, true, UTF_8)) {
            programa.accept(new Consola(entrada, salida));
        }
        return datos.toString(UTF_8).replace("\r\n", "\n");
    }

    private static void contiene(String salida, String... fragmentos) {
        for (String fragmento : fragmentos) {
            comprobar(salida.contains(fragmento), "Falta en la salida: " + fragmento);
        }
    }

    private static void comprobar(boolean condicion, String mensaje) {
        if (!condicion) throw new AssertionError(mensaje);
    }
}
