//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
abstract class Plan {
    protected double tarifaBase;

    // Esta parte es el CONSTRUCTOR, sirve para inicializar los atributos del objeto cuando se cree
    public Plan(double tarifaBase) {
        this.tarifaBase = tarifaBase;
    }

    public abstract double calcularMonto();
}

class PlanHogar extends Plan {
    public PlanHogar(double tarifaBase) {
        super(tarifaBase);
    }

    @Override
    public double calcularMonto() {
        return tarifaBase;
    }
}

class PlanComercio extends Plan {
    private int cantidadDispositivos;
    private double adicionalPorDispositivo;

    public PlanComercio(double tarifaBase, int cantidadDispositivos, double adicionalPorDispositivo) {
        super(tarifaBase);
        this.cantidadDispositivos = cantidadDispositivos;
        this.adicionalPorDispositivo = adicionalPorDispositivo;
    }

    @Override
    public double calcularMonto() {
        return tarifaBase + (cantidadDispositivos * adicionalPorDispositivo);
    }
}

class PlanCorporativo extends Plan {
    private double descuentoPorcentual;

    public PlanCorporativo(double tarifaBase, double descuentoPorcentual) {
        super(tarifaBase);
        this.descuentoPorcentual = descuentoPorcentual;
    }

    @Override
    public double calcularMonto() {
        return tarifaBase * (1 - descuentoPorcentual);
    }
}





