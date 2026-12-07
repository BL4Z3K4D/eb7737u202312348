package pc27737u202114790.eb7737u202312348.charging.application.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Indicates that another reservation updated the station concurrently.
 *
 * @author BL4Z3K4D
 */
@ResponseStatus(HttpStatus.CONFLICT)
public class ConcurrentReservationException extends RuntimeException {

    /**
     * Creates a conflict exception for a station reservation race.
     *
     * @param stationId the station whose version changed concurrently
     * @param cause the optimistic locking failure
     */
    public ConcurrentReservationException(Long stationId, Throwable cause) {
        super("A concurrent reservation changed charging station " + stationId, cause);
    }
}
