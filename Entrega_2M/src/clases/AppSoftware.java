package clases;

import java.io.PrintStream;

public abstract class AppSoftware {
    private String lenguajeProgramacion;
    private boolean baseDeDatos;
    private double complejidad;
    private int lineasCodigo;
    private int casosTest;

    protected AppSoftware() {}

    protected AppSoftware(String lenguajeProgramacion, boolean baseDeDatos, double complejidad,
                          int lineasCodigo, int casosTest) {
        setLenguajeProgramacion(lenguajeProgramacion);
        setBaseDeDatos(baseDeDatos);
        setComplejidad(complejidad);
        setLineasCodigo(lineasCodigo);
        setCasosTest(casosTest);
    }

    public String getLenguajeProgramacion() {
        return lenguajeProgramacion;
    }

    public void setLenguajeProgramacion(String lenguajeProgramacion) {
        this.lenguajeProgramacion = lenguajeProgramacion;
    }

    public boolean isBaseDeDatos() {
        return baseDeDatos;
    }

    public void setBaseDeDatos(boolean baseDeDatos) {
        this.baseDeDatos = baseDeDatos;
    }

    public double getComplejidad() {
        return complejidad;
    }

    public void setComplejidad(double complejidad) {
        validarComplejidad(complejidad);
        this.complejidad = complejidad;
    }

    private static void validarComplejidad(double valor) {
        if (!Double.isFinite(valor) || valor < 0) {
            throw new IllegalArgumentException("La complejidad debe ser finita y no negativa.");
        }
    }

    public int getLineasCodigo() {
        return lineasCodigo;
    }

    public void setLineasCodigo(int lineasCodigo) {
        if (lineasCodigo < 0) throw new IllegalArgumentException("Las líneas no pueden ser negativas.");
        this.lineasCodigo = lineasCodigo;
    }

    public int getCasosTest() {
        return casosTest;
    }

    public void setCasosTest(int casosTest) {
        if (casosTest < 0) throw new IllegalArgumentException("Las pruebas no pueden ser negativas.");
        this.casosTest = casosTest;
    }

    public int calcularCalidad(double complejidad) {
        validarComplejidad(complejidad);
        int puntos = 100;
        if (complejidad > 50) puntos -= 50;
        else if (complejidad > 20) puntos -= 30;
        else if (complejidad > 10) puntos -= 10;

        // El ajuste por pruebas se suma al del tramo de complejidad.
        if (complejidad >= 50 && casosTest <= 3000) puntos -= 20;
        return puntos;
    }

    protected static String siNo(boolean valor) {
        return valor ? "Sí" : "No";
    }

    protected abstract String caracteristicas();

    public void imprimirStack(PrintStream salida) {
        salida.println(caracteristicas());
        salida.println("Lenguaje: " + lenguajeProgramacion);
        salida.println("Base de datos: " + siNo(baseDeDatos));
        salida.println("Líneas de código: " + lineasCodigo);
        salida.println("Complejidad: " + complejidad);
        salida.println("Casos de prueba: " + casosTest);
        salida.println("Calidad: " + calcularCalidad(complejidad) + "/100");
    }

    public void imprimirStack() {
        imprimirStack(System.out);
    }
}
