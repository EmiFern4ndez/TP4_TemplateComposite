package punto2;

public class Spike implements ItemProyecto {
    private final double horas;

    public Spike(double horas) {
        this.horas = horas;
    }

    @Override
    public double tiempoEstimado() {
        return horas;
    }
}
