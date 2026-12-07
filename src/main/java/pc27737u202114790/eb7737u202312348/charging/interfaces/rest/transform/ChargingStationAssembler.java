package pc27737u202114790.eb7737u202312348.charging.interfaces.rest.transform;

import pc27737u202114790.eb7737u202312348.charging.domain.model.aggregates.ChargingStation;
import pc27737u202114790.eb7737u202312348.charging.interfaces.rest.dto.response.ChargingStationResponse;
import org.springframework.stereotype.Component;

/**
 * Maps charging station aggregates to public REST representations.
 *
 * @author BL4Z3K4D
 */
@Component
public class ChargingStationAssembler {

    /**
     * Maps a station aggregate including its calculated status.
     *
     * @param station station aggregate
     * @return station response without audit or persistence-version fields
     */
    public ChargingStationResponse toResponse(ChargingStation station) {
        return new ChargingStationResponse(
                station.getId(),
                station.getStationCode(),
                station.getLocationCode(),
                station.getAvailableEnergy(),
                station.getActiveSessionId(),
                station.getStationStatus());
    }
}
