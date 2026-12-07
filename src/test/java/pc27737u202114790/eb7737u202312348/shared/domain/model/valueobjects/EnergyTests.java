package pc27737u202114790.eb7737u202312348.shared.domain.model.valueobjects;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EnergyTests {

    @Test
    void equalityAndHashCodeIgnoreAmountScale() {
        Energy first = new Energy(new BigDecimal("80.0"), EnergyUnit.KWH);
        Energy second = new Energy(new BigDecimal("80.00"), EnergyUnit.KWH);

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void subtractReturnsDifferenceWhenUnitsMatch() {
        Energy result = new Energy(new BigDecimal("80.00"), EnergyUnit.KWH)
                .subtract(new Energy(new BigDecimal("12.50"), EnergyUnit.KWH));

        assertEquals(new Energy(new BigDecimal("67.50"), EnergyUnit.KWH), result);
    }

    @Test
    void subtractRejectsDifferentUnitsAndNegativeResult() {
        Energy available = new Energy(new BigDecimal("80.00"), EnergyUnit.KWH);

        assertThrows(IllegalArgumentException.class,
                () -> available.subtract(new Energy(new BigDecimal("1"), EnergyUnit.WH)));
        assertThrows(IllegalArgumentException.class,
                () -> available.subtract(new Energy(new BigDecimal("80.01"), EnergyUnit.KWH)));
    }

    @Test
    void rejectsAmountsNotRepresentableAsDecimal15Scale2() {
        assertThrows(IllegalArgumentException.class,
                () -> new Energy(new BigDecimal("-0.01"), EnergyUnit.KWH));
        assertThrows(IllegalArgumentException.class,
                () -> new Energy(new BigDecimal("0.001"), EnergyUnit.KWH));
        assertThrows(IllegalArgumentException.class,
                () -> new Energy(new BigDecimal("10000000000000"), EnergyUnit.KWH));
        assertNotEquals(new Energy(BigDecimal.ZERO, EnergyUnit.KWH),
                new Energy(BigDecimal.ZERO, EnergyUnit.WH));
    }
}
