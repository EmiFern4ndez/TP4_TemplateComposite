package test;

import org.junit.jupiter.api.Test;
import punto3.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class testPunto3 {
    @Test
    public void calculoMontoIndividual() {
        Hogar hogar = new Hogar(100.50);
        Automovil automovil = new Automovil(200.75);
        Vida vida = new Vida(300.25);
        Medico medico = new Medico(400.00);
        assertEquals(100.50, hogar.calcularMonto(), 0.01);
        assertEquals(200.75, automovil.calcularMonto(), 0.01);
        assertEquals(300.25, vida.calcularMonto(), 0.01);
        assertEquals(400.00, medico.calcularMonto(), 0.01);
    }

    @Test
    public void calculoMontoPorPaquete() {
        Hogar hogar = new Hogar(100.50);
        Automovil automovil = new Automovil(200.50);
        Vida vida = new Vida(300.25);
        Medico medico = new Medico(400.00);

        Paquete paquete = new Paquete();
        paquete.agregarSeguro(hogar);
        paquete.agregarSeguro(automovil);

        assertEquals(270.9, paquete.calcularMonto(), 0.001);

        Paquete paquete2 = new Paquete();
        paquete2.agregarSeguro(hogar);
        paquete2.agregarSeguro(automovil);
        paquete2.agregarSeguro(vida);
        paquete2.agregarSeguro(medico);

        assertEquals(801, paquete2.calcularMonto(), 0.001);

    }
}
