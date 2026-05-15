package punto4;

public abstract class CalculadorGeneral implements Calculador{
    private LogTransaction log;
    private int mesEnPromocion;

    protected CalculadorGeneral(LogTransaction log, int mesEnPromocion) {
        this.log = log;
        this.mesEnPromocion = mesEnPromocion;
    }

    @Override
    public double calcularPrecio(double precio) {
        double precioTotal = precio;
        precioTotal += precio * porcentajeIVA();
        log.log(this.getClass().getName());
        return precioTotal;
    }

    protected int mesEnPromocion() {
        return mesEnPromocion;
    }

    protected abstract double porcentajeIVA();
}
