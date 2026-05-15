package test;
import org.junit.jupiter.api.Test;
import punto5.Remera;
import punto5.RemeraImportada;
import punto5.RemeraNacional;

import static org.junit.jupiter.api.Assertions.assertEquals;
public class testPunto5 {
    @Test
    public void calcularPrecioVentaRemeraImportada() {
        Remera remera = new RemeraImportada(1000);
        assertEquals(1350, remera.calcularPrecioVenta());
    }

    @Test
    public void calcularPrecioVentaRemeraNacional() {
        Remera remera = new RemeraNacional(1000);
        assertEquals(937.25, remera.calcularPrecioVenta());
    }
}
