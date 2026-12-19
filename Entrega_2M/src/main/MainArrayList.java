package main;

import java.util.Collections;
import java.util.NoSuchElementException;

public class MainArrayList {
    public static void main(String[] args) {
        ejecutar(new Consola());
    }

    static void ejecutar(Consola consola) {
        try {
            var permisos = consola.permisos();
            Collections.sort(permisos);
            permisos.forEach(consola.salida::println);
        } catch (NoSuchElementException fin) {
            consola.salida.println("Entrada finalizada.");
        }
    }
}
