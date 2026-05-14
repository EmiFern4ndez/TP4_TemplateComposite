package punto1;

import java.util.ArrayList;
import java.util.List;

public abstract class ConGenteACargo extends Empleado {
    protected List<Empleado> subordinados;

    protected ConGenteACargo(String nombre, double salario) {
        super(nombre, salario);
        this.subordinados = new ArrayList<>();
    }

    public void agregarSubordinado(Empleado e) {
        subordinados.add(e);
    }

    @Override
    public double calcularSalario() {
        double total = this.salario;
        for (Empleado e : subordinados) {
            total += e.calcularSalario();
        }
        return total;
    }
}
