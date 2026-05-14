package punto2;

public class Tarea implements ItemProyecto {
    private final double horas;

    public Tarea(double horas) {
        this.horas = horas;
    }

    @Override
    public double tiempoEstimado() {
        return horas;
    }
}
