package punto3;

public class Hogar implements Seguro {
    private double monto;

    public Hogar(double monto) {
        this.monto = monto;
    }

    @Override
    public double calcularMonto() {
        return monto;
    }
}
