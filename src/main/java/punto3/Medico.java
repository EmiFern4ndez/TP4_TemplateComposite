package punto3;

public class Medico implements Seguro {
    private double monto;

    public Medico(double monto) {
        this.monto = monto;
    }

    @Override
    public double calcularMonto() {
        return monto;
    }
}
