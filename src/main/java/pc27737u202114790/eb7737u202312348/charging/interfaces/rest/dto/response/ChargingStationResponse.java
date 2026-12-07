package pc27737u202114790.eb7737u202312348.charging.interfaces.rest.dto.response;

import pc27737u202114790.eb7737u202312348.charging.domain.model.aggregates.ChargingStationStatus;
import pc27737u202114790.eb7737u202312348.shared.domain.model.valueobjects.Energy;

/**
 * Public representation of a charging station and its calculated status.
 *
 * @param id station identifier
 * @param stationCode station code
 * @param locationCode station location code
 * @param availableEnergy energy available for new reservations
 * @param activeSessionId occupying session ID, if any
 * @param stationStatus calculated availability
 * @author BL4Z3K4D
 */
public record ChargingStationResponse(
        Long id,
        String stationCode,
        String locationCode,
        Energy availableEnergy,
        Long activeSessionId,
        ChargingStationStatus stationStatus) {
}
