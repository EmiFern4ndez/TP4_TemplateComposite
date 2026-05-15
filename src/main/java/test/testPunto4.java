package test;
import org.junit.jupiter.api.Test;
import punto4.Calculador;
import punto4.CalculadorJubilado;
import punto4.CalculadorNoJubilado;
import punto4.LogTransaction;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class testPunto4 {
    @Test
    public void calcularPrecioJubiladoEnMesDePromocion() {
        LogTransaction log = mensaje -> {};
        Calculador calculador = new CalculadorJubilado(log, LocalDate.now().getMonthValue());
        assertEquals(1000, calculador.calcularPrecio(1000));
    }

    @Test
    public void calcularPrecioNoJubiladoEnMesDePromocion() {
        LogTransaction log = mensaje -> {};
        Calculador calculador = new CalculadorNoJubilado(log, LocalDate.now().getMonthValue());
        assertEquals(1150, calculador.calcularPrecio(1000));
    }
}
