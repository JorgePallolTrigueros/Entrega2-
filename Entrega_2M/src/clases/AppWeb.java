package clases;

public class AppWeb extends AppSoftware {
    private String nombreBackend;
    private String nombreFrontend;

    public AppWeb() {}

    public AppWeb(String lenguajeProgramacion, boolean baseDeDatos, double complejidad, int lineasCodigo,
                  int casosTest, String nombreBackend, String nombreFrontend) {
        super(lenguajeProgramacion, baseDeDatos, complejidad, lineasCodigo, casosTest);
        this.nombreBackend = nombreBackend;
        this.nombreFrontend = nombreFrontend;
    }

    public String getNombreBackend() {
        return nombreBackend;
    }

    public void setNombreBackend(String nombreBackend) {
        this.nombreBackend = nombreBackend;
    }

    public String getNombreFrontend() {
        return nombreFrontend;
    }

    public void setNombreFrontend(String nombreFrontend) {
        this.nombreFrontend = nombreFrontend;
    }

    @Override
    protected String caracteristicas() {
        return "Aplicación web\nFrontend: " + nombreFrontend + "\nBackend: " + nombreBackend;
    }
}
