package pc27737u202114790.eb7737u202312348.charging.application.services;

import pc27737u202114790.eb7737u202312348.charging.application.exceptions.ChargingStationNotFoundException;
import pc27737u202114790.eb7737u202312348.charging.application.exceptions.ChargingStationConflictException;
import pc27737u202114790.eb7737u202312348.charging.domain.exceptions.ChargingStationUnavailableException;
import pc27737u202114790.eb7737u202312348.charging.domain.exceptions.EnergyUnitMismatchException;
import pc27737u202114790.eb7737u202312348.charging.domain.exceptions.InsufficientAvailableEnergyException;
import pc27737u202114790.eb7737u202312348.charging.domain.model.aggregates.ChargingSession;
import pc27737u202114790.eb7737u202312348.charging.domain.model.aggregates.ChargingStation;
import pc27737u202114790.eb7737u202312348.charging.domain.repositories.ChargingStationRepository;
import org.springframework.stereotype.Component;

import java.util.Objects;

/**
 * Validates a session registration against its station in the charging bounded context.
 *
 * @author BL4Z3K4D
 */
@Component
public class ChargingSessionRegistrationValidator {

    private final ChargingStationRepository chargingStationRepository;

    /**
     * Creates a validator using the charging station repository port.
     *
     * @param chargingStationRepository repository used to retrieve the station aggregate
     */
    public ChargingSessionRegistrationValidator(ChargingStationRepository chargingStationRepository) {
        this.chargingStationRepository = Objects.requireNonNull(
                chargingStationRepository, "Charging station repository is required");
    }

    /**
     * Validates station eligibility and requested energy for a pending session aggregate.
     *
     * @param session the pending session aggregate created from the request
     * @return the validated session, ready for persistence
     * @throws ChargingStationNotFoundException if the station does not exist
     * @throws ChargingStationConflictException if the station is not eligible
     * @throws EnergyUnitMismatchException if the requested unit differs from the station unit
     * @throws InsufficientAvailableEnergyException if requested energy exceeds available energy
     */
    public ChargingSession validate(ChargingSession session) {
        Objects.requireNonNull(session, "Charging session is required");
        ChargingStation station = chargingStationRepository.findById(session.getStationId())
                .orElseThrow(() -> new ChargingStationNotFoundException(session.getStationId()));
        try {
            station.validateReservation(session.getRequestedEnergy());
        } catch (ChargingStationUnavailableException exception) {
            throw new ChargingStationConflictException(session.getStationId());
        }
        return session;
    }
}
