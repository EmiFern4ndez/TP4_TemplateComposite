package punto4;

import java.time.LocalDate;

public class CalculadorNoJubilado extends CalculadorGeneral {
    public CalculadorNoJubilado (LogTransaction log, int mesEnPromocion) {
        super(log, mesEnPromocion);
    }

    @Override
    protected double porcentajeIVA() {
        if (LocalDate.now().getMonthValue() == mesEnPromocion()) {
            return 0.15;
        }
        return 0.21;
    }
}
