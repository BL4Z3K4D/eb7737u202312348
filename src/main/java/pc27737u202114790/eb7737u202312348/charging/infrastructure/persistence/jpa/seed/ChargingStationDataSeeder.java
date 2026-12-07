package pc27737u202114790.eb7737u202312348.charging.infrastructure.persistence.jpa.seed;

import pc27737u202114790.eb7737u202312348.charging.infrastructure.persistence.jpa.entities.ChargingStationEntity;
import pc27737u202114790.eb7737u202312348.charging.infrastructure.persistence.jpa.repositories.SpringDataChargingStationRepository;
import pc27737u202114790.eb7737u202312348.shared.domain.model.valueobjects.EnergyUnit;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

/**
 * Seeds the charging station catalog once when the application is ready.
 *
 * @author BL4Z3K4D
 */
@Component
public class ChargingStationDataSeeder {

    private final SpringDataChargingStationRepository stationRepository;

    /**
     * Creates the seeder using the station persistence repository.
     *
     * @param stationRepository repository used to inspect and insert station entities
     */
    public ChargingStationDataSeeder(SpringDataChargingStationRepository stationRepository) {
        this.stationRepository = Objects.requireNonNull(
                stationRepository, "Charging station repository is required");
    }

    /**
     * Inserts the reference stations only when no station rows exist.
     * Station IDs are left unset so the database generates the actual identifiers.
     *
     * @param event application-ready event
     */
    @EventListener(ApplicationReadyEvent.class)
    @Transactional
    public void seedChargingStations(ApplicationReadyEvent event) {
        if (stationRepository.count() != 0) {
            return;
        }

        stationRepository.saveAll(List.of(
                station("EM-200001", "LIM01", "80", EnergyUnit.KWH),
                station("EM-200002", "LIM02", "120000", EnergyUnit.WH),
                station("EM-200003", "LIM03", "0", EnergyUnit.KWH),
                station("EM-200004", "LIM04", "65.5", EnergyUnit.KWH)));
    }

    private static ChargingStationEntity station(
            String stationCode,
            String locationCode,
            String amount,
            EnergyUnit unit) {
        return new ChargingStationEntity(
                stationCode,
                locationCode,
                new BigDecimal(amount),
                unit,
                null);
    }
}
