package pc27737u202114790.eb7737u202312348.charging.application.services;

import pc27737u202114790.eb7737u202312348.charging.domain.events.ChargingSessionCreatedEvent;
import pc27737u202114790.eb7737u202312348.charging.domain.model.aggregates.ChargingSession;
import pc27737u202114790.eb7737u202312348.charging.domain.repositories.ChargingSessionRepository;
import pc27737u202114790.eb7737u202312348.shared.domain.model.valueobjects.Energy;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Coordinates atomic session persistence and synchronous station reservation.
 *
 * @author BL4Z3K4D
 */
@Service
public class RegisterChargingSessionService {

    private final ChargingSessionRegistrationValidator registrationValidator;
    private final ChargingSessionRepository chargingSessionRepository;
    private final ApplicationEventPublisher eventPublisher;

    /**
     * Creates the application service.
     *
     * @param registrationValidator validates the station before persistence
     * @param chargingSessionRepository persists the session aggregate
     * @param eventPublisher publishes the created event synchronously
     */
    public RegisterChargingSessionService(
            ChargingSessionRegistrationValidator registrationValidator,
            ChargingSessionRepository chargingSessionRepository,
            ApplicationEventPublisher eventPublisher) {
        this.registrationValidator = Objects.requireNonNull(
                registrationValidator, "Registration validator is required");
        this.chargingSessionRepository = Objects.requireNonNull(
                chargingSessionRepository, "Charging session repository is required");
        this.eventPublisher = Objects.requireNonNull(eventPublisher, "Event publisher is required");
    }

    /**
     * Validates and persists a session, then reserves station energy in the same transaction.
     *
     * @param stationId the station receiving the reservation
     * @param vehiclePlate the requesting vehicle's plate
     * @param requestedEnergy the requested energy
     * @param requestedAt the request time
     * @return the persisted session with its generated ID
     */
    @Transactional(rollbackFor = Exception.class)
    public ChargingSession register(
            Long stationId,
            String vehiclePlate,
            Energy requestedEnergy,
            LocalDateTime requestedAt) {
        ChargingSession validatedSession = registrationValidator.validateAndCreate(
                stationId, vehiclePlate, requestedEnergy, requestedAt);
        ChargingSession savedSession = chargingSessionRepository.save(validatedSession);
        eventPublisher.publishEvent(new ChargingSessionCreatedEvent(
                savedSession.getStationId(),
                savedSession.getId(),
                savedSession.getRequestedEnergy(),
                savedSession.getRequestedAt()));
        return savedSession;
    }
}
