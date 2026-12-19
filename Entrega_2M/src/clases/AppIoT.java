package clases;

public class AppIoT extends AppSoftware {
    private boolean interfazGrafica;
    private boolean wifi;
    private EProtocols protocolo;

    public AppIoT() {}

    public AppIoT(String lenguajeProgramacion, boolean baseDeDatos, double complejidad, int lineasCodigo,
                  int casosTest, boolean interfazGrafica, boolean wifi, EProtocols protocolo) {
        super(lenguajeProgramacion, baseDeDatos, complejidad, lineasCodigo, casosTest);
        this.interfazGrafica = interfazGrafica;
        this.wifi = wifi;
        this.protocolo = protocolo;
    }

    public EProtocols getProtocolo() {
        return protocolo;
    }

    public void setProtocolo(EProtocols protocolo) {
        this.protocolo = protocolo;
    }

    public boolean isInterfazGrafica() {
        return interfazGrafica;
    }

    public void setInterfazGrafica(boolean interfazGrafica) {
        this.interfazGrafica = interfazGrafica;
    }

    public boolean isWifi() {
        return wifi;
    }

    public void setWifi(boolean wifi) {
        this.wifi = wifi;
    }

    @Override
    protected String caracteristicas() {
        return "Aplicación IoT\nInterfaz gráfica: " + siNo(interfazGrafica)
                + "\nWi-Fi: " + siNo(wifi) + "\nProtocolo: " + protocolo;
    }
}
