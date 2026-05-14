package punto1;

public class EmpleadoRegular extends Empleado{

    public EmpleadoRegular(String nombre, double salario) {
        super(nombre, salario);
    }

    @Override
    public double calcularSalario() {
        return this.salario;
    }
}
