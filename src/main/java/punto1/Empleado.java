package punto1;

public abstract class Empleado {
    protected String nombre;
    protected double salario;

    protected Empleado(String nombre, double salario) {
        this.nombre = nombre;
        this.salario = salario;
    }

    public abstract double calcularSalario();
}
