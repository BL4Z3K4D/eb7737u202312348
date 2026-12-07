package pc27737u202114790.eb7737u202312348.charging.domain.model.aggregates;

import pc27737u202114790.eb7737u202312348.shared.domain.model.valueobjects.Energy;
import pc27737u202114790.eb7737u202312348.shared.domain.model.valueobjects.EnergyUnit;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ChargingStationTests {

    @Test
    void eligibilityDependsOnPositiveEnergyAndFreeConnector() {
        ChargingStation available = new ChargingStation(1L, "EM-200001", "LIM01",
                new Energy(new BigDecimal("80"), EnergyUnit.KWH));
        ChargingStation occupied = new ChargingStation(2L, "EM-200002", "LIM02",
                new Energy(new BigDecimal("80"), EnergyUnit.KWH), 10L);
        ChargingStation empty = new ChargingStation(3L, "EM-200003", "LIM03",
                new Energy(BigDecimal.ZERO, EnergyUnit.KWH));

        assertTrue(available.isEligibleForCharging());
        assertTrue(occupied.getStationStatus() == ChargingStationStatus.UNAVAILABLE);
        assertFalse(occupied.isEligibleForCharging());
        assertFalse(empty.isEligibleForCharging());
    }

    @Test
    void validatesStationCodeAndRequiredLocation() {
        Energy energy = new Energy(new BigDecimal("80"), EnergyUnit.KWH);

        assertThrows(IllegalArgumentException.class,
                () -> new ChargingStation(1L, "EM-20001", "LIM01", energy));
        assertThrows(IllegalArgumentException.class,
                () -> new ChargingStation(1L, "EM-200001", " ", energy));
    }
}
