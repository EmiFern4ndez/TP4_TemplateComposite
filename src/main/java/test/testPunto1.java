package test;

import org.junit.jupiter.api.Test;
import punto1.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class testPunto1 {
    @Test
    public void calculoSinGenteACargo() {
        Gerente gerente = new Gerente("Juan", 5000);
        MandoMedio mandoMedio = new MandoMedio("Pedro", 3000);
        LiderDeProyecto liderDeProyecto = new LiderDeProyecto("Maria", 4000);
        Director director = new Director("Ana", 6000);

        assertEquals(5000, gerente.calcularSalario(), 0);
        assertEquals(3000, mandoMedio.calcularSalario(), 0);
        assertEquals(4000, liderDeProyecto.calcularSalario(), 0);
        assertEquals(6000, director.calcularSalario(), 0);
    }

    @Test
    public void calculoConGenteACargo() {
        Director director = new Director("Ana", 6000);
        Gerente gerente = new Gerente("Juan", 5000);
        MandoMedio mandoMedio = new MandoMedio("Pedro", 3000);
        LiderDeProyecto liderDeProyecto = new LiderDeProyecto("Maria", 4000);
        EmpleadoRegular empleadoRegular1 = new EmpleadoRegular("Juan", 1000);
        EmpleadoRegular empleadoRegular2 = new EmpleadoRegular("Paco", 1000);
        EmpleadoRegular empleadoRegular3 = new EmpleadoRegular("Maria", 1000);

        director.agregarSubordinado(gerente);
        gerente.agregarSubordinado(mandoMedio);
        mandoMedio.agregarSubordinado(liderDeProyecto);
        liderDeProyecto.agregarSubordinado(empleadoRegular1);
        liderDeProyecto.agregarSubordinado(empleadoRegular2);
        liderDeProyecto.agregarSubordinado(empleadoRegular3);

        assertEquals(21000, director.calcularSalario(), 0);
    }
}
