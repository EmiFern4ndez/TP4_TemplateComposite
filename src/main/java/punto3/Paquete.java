package punto3;

import java.util.ArrayList;
import java.util.List;

public class Paquete implements Seguro {
    public static final double DESCUENTOPORSEGURO = 0.05;
    private List<Seguro> seguros;

    public Paquete() {
        this.seguros = new ArrayList<>();
    }

    public void agregarSeguro(Seguro seguro) {
        this.seguros.add(seguro);
    }

    @Override
    public double calcularMonto() {
        double monto = 0;
        double descuento = DESCUENTOPORSEGURO * seguros.size();
        for (Seguro seguro : seguros) {
            monto += seguro.calcularMonto();
        }
        return monto * (1 - descuento);
    }
}
