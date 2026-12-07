package pc27737u202114790.eb7737u202312348.charging.application.services;

import pc27737u202114790.eb7737u202312348.charging.domain.model.aggregates.ChargingStation;
import pc27737u202114790.eb7737u202312348.charging.domain.repositories.ChargingStationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

/**
 * Application query service for the charging station catalog.
 *
 * @author BL4Z3K4D
 */
@Service
public class GetChargingStationsService {

    private final ChargingStationRepository chargingStationRepository;

    /**
     * Creates the query service.
     *
     * @param chargingStationRepository repository used to retrieve stations
     */
    public GetChargingStationsService(ChargingStationRepository chargingStationRepository) {
        this.chargingStationRepository = Objects.requireNonNull(
                chargingStationRepository, "Charging station repository is required");
    }

    /**
     * Retrieves all stations for the read endpoint.
     *
     * @return all charging station aggregates
     */
    @Transactional(readOnly = true)
    public List<ChargingStation> getAll() {
        return chargingStationRepository.findAll();
    }
}
