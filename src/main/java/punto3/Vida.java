package punto3;

public class Vida implements Seguro {
    private double monto;

    public Vida(double monto) {
        this.monto = monto;
    }

    @Override
    public double calcularMonto() {
        return monto;
    }
}
