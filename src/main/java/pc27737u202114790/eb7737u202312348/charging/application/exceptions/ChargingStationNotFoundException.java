package pc27737u202114790.eb7737u202312348.charging.application.exceptions;

/**
 * Indicates that a requested station does not exist in the charging bounded context.
 *
 * @author BL4Z3K4D
 */
public class ChargingStationNotFoundException extends RuntimeException {

    /**
     * Creates an exception for an unknown station.
     *
     * @param stationId the missing station identifier
     */
    public ChargingStationNotFoundException(Long stationId) {
        super("Charging station " + stationId + " was not found");
    }
}
