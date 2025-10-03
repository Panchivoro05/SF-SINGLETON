
package patronsingleton;

public class PatronSingleton {

    public static void main(String[] args) {
        Configuracion c1 = Configuracion.getInstancia();
        c1.mostrarConfig();
        
        c1.setModoEjecucion("Desarrollo");
        c1.setMoneda("PEN");
        c1.setImpuesto(0.19);
        
        Configuracion c2 = Configuracion.getInstancia();
        c2.mostrarConfig();
        
        Configuracion c3 = Configuracion.getInstancia();
        c3.mostrarConfig();
       
       
    }
    
}
