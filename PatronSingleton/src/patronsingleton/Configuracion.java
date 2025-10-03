package patronsingleton;


public class Configuracion {
    private static Configuracion instancia;
    
    private String modoEjecucion;
    private String moneda;
    private double impuesto;

    private Configuracion() {
        this.modoEjecucion = "Produccion";
        this.moneda = "USD";
        this.impuesto = 0.18;
    }
    
    public static Configuracion getInstancia() {
        if (instancia == null) {
            instancia = new Configuracion();
        }
        return instancia;
    }

    public String getModoEjecucion() {
        return modoEjecucion;
    }

    public void setModoEjecucion(String modoEjecucion) {
        this.modoEjecucion = modoEjecucion;
    }

    public String getMoneda() {
        return moneda;
    }

    public void setMoneda(String moneda) {
        this.moneda = moneda;
    }

    public double getImpuesto() {
        return impuesto;
    }

    public void setImpuesto(double impuesto) {
        this.impuesto = impuesto;
    }
    
    public void mostrarConfig(){
        System.out.println("Modo: " + modoEjecucion + "  Moneda: " + moneda + "  Impuesto: " + impuesto);
    }
    
    
}
