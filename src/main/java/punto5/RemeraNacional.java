package punto5;

public class RemeraNacional extends Remera {

    public RemeraNacional(double precio) {
        super(precio);
    }

    @Override
    protected double recargo() {
        return 0.015;
    }

    @Override
    protected double impuestoAduanero() {
        return 0;
    }

    @Override
    protected double bonificacion() {
        return 0.2;
    }

    @Override
    protected double importeComercio() {
        return 0.15;
    }
}
