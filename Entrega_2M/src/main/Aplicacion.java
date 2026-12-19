package main;

import clases.AppIoT;
import clases.AppMobile;
import clases.AppSoftware;
import clases.AppWeb;
import interfaces.AppMovileServiceImplement;
import interfaces.AppWebServiceImplements;
import interfaces.ApploTServiceImplement;

import java.util.NoSuchElementException;

public class Aplicacion {
    public static void main(String[] args) {
        ejecutar(new Consola());
    }

    static void ejecutar(Consola consola) {
        try {
            while (true) {
                int opcion = consola.entero("\n1. Móvil   2. Web   3. IoT   4. Salir", 1, 4);
                if (opcion == 4) return;

                String lenguaje = consola.texto("Lenguaje de programación:");
                boolean baseDeDatos = consola.confirmar("¿Usa base de datos?");
                int lineas = consola.entero("Líneas de código:", 0, Integer.MAX_VALUE);
                double complejidad = consola.complejidad();
                int pruebas = consola.entero("Casos de prueba:", 0, Integer.MAX_VALUE);

                AppSoftware app = switch (opcion) {
                    case 1 -> movil(consola);
                    case 2 -> web(consola);
                    case 3 -> iot(consola);
                    default -> throw new IllegalStateException("Opción desconocida");
                };
                app.setLenguajeProgramacion(lenguaje);
                app.setBaseDeDatos(baseDeDatos);
                app.setLineasCodigo(lineas);
                app.setComplejidad(complejidad);
                app.setCasosTest(pruebas);
                app.imprimirStack(consola.salida);
            }
        } catch (NoSuchElementException fin) {
            consola.salida.println("Entrada finalizada.");
        }
    }

    private static AppMobile movil(Consola consola) {
        AppMobile app = new AppMovileServiceImplement().createApp();
        app.setPermisos(consola.permisos().toArray(String[]::new));
        app.setTecnologiaHibrida(!consola.confirmar("¿Usa tecnología nativa?"));
        return app;
    }

    private static AppWeb web(Consola consola) {
        AppWeb app = new AppWebServiceImplements().createApp();
        app.setNombreFrontend(consola.texto("Frontend:"));
        app.setNombreBackend(consola.texto("Backend:"));
        return app;
    }

    private static AppIoT iot(Consola consola) {
        AppIoT app = new ApploTServiceImplement().createApp();
        app.setInterfazGrafica(consola.confirmar("¿Usa interfaz gráfica?"));
        app.setWifi(consola.confirmar("¿Usa Wi-Fi?"));
        app.setProtocolo(consola.protocolo());
        return app;
    }
}
