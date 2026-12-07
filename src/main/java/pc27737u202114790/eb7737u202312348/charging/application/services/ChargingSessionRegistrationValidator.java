package pc27737u202114790.eb7737u202312348.charging.application.services;

import pc27737u202114790.eb7737u202312348.charging.application.exceptions.ChargingStationNotFoundException;
import pc27737u202114790.eb7737u202312348.charging.application.exceptions.ChargingStationConflictException;
import pc27737u202114790.eb7737u202312348.charging.domain.exceptions.ChargingStationUnavailableException;
import pc27737u202114790.eb7737u202312348.charging.domain.exceptions.EnergyUnitMismatchException;
import pc27737u202114790.eb7737u202312348.charging.domain.exceptions.InsufficientAvailableEnergyException;
import pc27737u202114790.eb7737u202312348.charging.domain.model.aggregates.ChargingSession;
import pc27737u202114790.eb7737u202312348.charging.domain.model.aggregates.ChargingStation;
import pc27737u202114790.eb7737u202312348.charging.domain.repositories.ChargingStationRepository;
import pc27737u202114790.eb7737u202312348.shared.domain.model.valueobjects.Energy;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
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
     * Validates station eligibility and requested energy, then creates a pending session aggregate.
     *
     * @param stationId the identifier of the station receiving the reservation
     * @param vehiclePlate the requesting vehicle's plate
     * @param requestedEnergy the requested energy
     * @param requestedAt the request time
     * @return a valid, pending session ready for the registration workflow
     * @throws ChargingStationNotFoundException if the station does not exist
     * @throws ChargingStationUnavailableException if the station is not eligible
     * @throws EnergyUnitMismatchException if the requested unit differs from the station unit
     * @throws InsufficientAvailableEnergyException if requested energy exceeds available energy
     */
    public ChargingSession validateAndCreate(
            Long stationId,
            String vehiclePlate,
            Energy requestedEnergy,
            LocalDateTime requestedAt) {
        ChargingSession session = ChargingSession.create(
                stationId, vehiclePlate, requestedEnergy, requestedAt);
        ChargingStation station = chargingStationRepository.findById(stationId)
                .orElseThrow(() -> new ChargingStationNotFoundException(stationId));
        try {
            station.validateReservation(requestedEnergy);
        } catch (ChargingStationUnavailableException exception) {
            throw new ChargingStationConflictException(stationId);
        }
        return session;
    }
}
