void main() {
    //Ejemplo para probar
    Plan plan = new PlanComercio(1000,2,200);
    FacturaMensual factura = new FacturaMensual(plan);
    Cliente cliente = new Cliente(factura, List.of("Sensor","Camara","Alarma"));

    System.out.println("Monto mensual: "+ cliente.calcularMontoMensual());
}
