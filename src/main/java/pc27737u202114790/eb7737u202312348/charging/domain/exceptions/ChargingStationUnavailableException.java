package pc27737u202114790.eb7737u202312348.charging.domain.exceptions;

/**
 * Indicates that a station cannot accept a new charging reservation.
 *
 * @author BL4Z3K4D
 */
public class ChargingStationUnavailableException extends RuntimeException {

    /**
     * Creates an exception for an ineligible station.
     *
     * @param stationId the unavailable station identifier
     */
    public ChargingStationUnavailableException(Long stationId) {
        super("Charging station " + stationId + " is not available");
    }
}
