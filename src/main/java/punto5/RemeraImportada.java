package punto5;

public class RemeraImportada extends Remera {

    public RemeraImportada(double precio) {
        super(precio);
    }

    @Override
    protected double recargo() {
        return 0.03;
    }

    @Override
    protected double impuestoAduanero() {
        return 0.05;
    }

    @Override
    protected double bonificacion() {
        return 0;
    }

    @Override
    protected double importeComercio() {
        return 0.25;
    }
}
