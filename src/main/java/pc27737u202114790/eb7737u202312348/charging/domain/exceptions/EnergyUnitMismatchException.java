package pc27737u202114790.eb7737u202312348.charging.domain.exceptions;

import pc27737u202114790.eb7737u202312348.shared.domain.model.valueobjects.EnergyUnit;

/**
 * Indicates that a reservation uses a different energy unit from its station.
 *
 * @author BL4Z3K4D
 */
public class EnergyUnitMismatchException extends RuntimeException {

    /**
     * Creates an exception describing the incompatible energy units.
     *
     * @param stationId the station identifier
     * @param stationUnit the unit configured for the station
     * @param requestedUnit the unit supplied in the reservation
     */
    public EnergyUnitMismatchException(
            Long stationId,
            EnergyUnit stationUnit,
            EnergyUnit requestedUnit) {
        super("Requested energy unit " + requestedUnit + " does not match station "
                + stationId + " unit " + stationUnit);
    }
}
