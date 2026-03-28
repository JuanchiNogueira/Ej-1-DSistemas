public class FacturaMensual {
    private Plan plan;

    public FacturaMensual(Plan plan){
        this.plan = plan;
    }

    public double calcularMonto(){
        return plan.calcularMonto();
    }
}