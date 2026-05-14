package punto3;

public class Automovil implements Seguro {
    private double monto;

    public Automovil(double monto) {
        this.monto = monto;
    }

    @Override
    public double calcularMonto() {
        return monto;
    }
}
