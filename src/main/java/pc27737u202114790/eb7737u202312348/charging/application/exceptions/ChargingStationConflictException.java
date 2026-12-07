package pc27737u202114790.eb7737u202312348.charging.application.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Indicates that the station is unavailable for another reservation.
 *
 * @author BL4Z3K4D
 */
@ResponseStatus(HttpStatus.CONFLICT)
public class ChargingStationConflictException extends RuntimeException {

    /**
     * Creates a conflict exception for an unavailable station.
     *
     * @param stationId the unavailable station identifier
     */
    public ChargingStationConflictException(Long stationId) {
        super("Charging station " + stationId + " is not available for a new reservation");
    }
}
