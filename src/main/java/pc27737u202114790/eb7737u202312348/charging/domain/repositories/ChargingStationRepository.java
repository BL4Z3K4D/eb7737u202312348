package pc27737u202114790.eb7737u202312348.charging.domain.repositories;

import pc27737u202114790.eb7737u202312348.charging.domain.model.aggregates.ChargingStation;

import java.util.List;
import java.util.Optional;

/**
 * Domain repository port for retrieving charging station aggregates.
 *
 * @author BL4Z3K4D
 */
public interface ChargingStationRepository {

    /**
     * Finds a charging station by its identifier.
     *
     * @param stationId the station identifier
     * @return the station if it exists
     */
    Optional<ChargingStation> findById(Long stationId);

    /**
     * Retrieves all charging stations.
     *
     * @return all station aggregates
     */
    List<ChargingStation> findAll();

    /**
     * Saves an updated charging station aggregate.
     *
     * @param station the aggregate state to persist
     * @return the persisted station aggregate
     */
    ChargingStation save(ChargingStation station);
}
