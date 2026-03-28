import java.util.List;

public class Cliente {
    private FacturaMensual factura;
    private List<String> dispositivos;

    public Cliente(FacturaMensual factura, List<String> dispositivos){
        this.factura = factura;
        this.dispositivos = dispositivos;
    }

    public double calcularMontoMensual(){
        return factura.calcularMonto();
    }
}
