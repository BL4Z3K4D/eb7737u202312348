package pc27737u202114790.eb7737u202312348.charging.domain.exceptions;

import java.math.BigDecimal;

/**
 * Indicates that a station does not have enough available energy for a reservation.
 *
 * @author BL4Z3K4D
 */
public class InsufficientAvailableEnergyException extends RuntimeException {

    /**
     * Creates an exception describing the requested and available amounts.
     *
     * @param stationId the station identifier
     * @param requestedAmount the requested energy amount
     * @param availableAmount the currently available energy amount
     */
    public InsufficientAvailableEnergyException(
            Long stationId,
            BigDecimal requestedAmount,
            BigDecimal availableAmount) {
        super("Station " + stationId + " has " + availableAmount
                + " energy available; " + requestedAmount + " was requested");
    }
}
