package clases;

public class AppMobile extends AppSoftware {
    private boolean tecnologiaHibrida;
    private String[] permisos = {};

    public AppMobile() {}

    public AppMobile(String[] permisos, String lenguajeProgramacion, boolean baseDeDatos,
                     double complejidad, int lineasCodigo, int casosTest, boolean tecnologiaHibrida) {
        super(lenguajeProgramacion, baseDeDatos, complejidad, lineasCodigo, casosTest);
        setPermisos(permisos);
        this.tecnologiaHibrida = tecnologiaHibrida;
    }

    public boolean isTecnologiaHibrida() {
        return tecnologiaHibrida;
    }

    public void setTecnologiaHibrida(boolean tecnologiaHibrida) {
        this.tecnologiaHibrida = tecnologiaHibrida;
    }

    public String getTecnologia() {
        return tecnologiaHibrida ? "Híbrida" : "Nativa";
    }

    public String[] getPermisos() {
        return permisos.clone();
    }

    public void setPermisos(String[] permisos) {
        this.permisos = permisos.clone();
    }

    @Override
    protected String caracteristicas() {
        String lista = permisos.length == 0 ? "Ninguno" : String.join(", ", permisos);
        return "Aplicación móvil\nTecnología: " + getTecnologia() + "\nPermisos: " + lista;
    }
}
