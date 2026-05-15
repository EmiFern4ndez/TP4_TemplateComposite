package punto5;

public abstract class Remera {
    private final double precioUnitario;

    protected Remera(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public double calcularPrecioVenta() {
        double precio = precioUnitario;
        precio += (precioUnitario * recargo()) + (precioUnitario * impuestoAduanero());
        precio -= precioUnitario * bonificacion();
        precio += precio * importeComercio();
        return precio;
    }

    protected abstract double recargo();
    protected abstract double impuestoAduanero();
    protected abstract double bonificacion();
    protected abstract double importeComercio();
}
