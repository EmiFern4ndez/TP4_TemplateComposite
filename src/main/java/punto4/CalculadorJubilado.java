package punto4;

import java.time.LocalDate;

public class CalculadorJubilado extends CalculadorGeneral {
    public CalculadorJubilado(LogTransaction log, int mesEnPromocion) {
        super(log, mesEnPromocion);
    }

    @Override
    protected double porcentajeIVA() {
        if (LocalDate.now().getMonthValue() == mesEnPromocion()) {
            return 0;
        }
        return 0.10;
    }
}
