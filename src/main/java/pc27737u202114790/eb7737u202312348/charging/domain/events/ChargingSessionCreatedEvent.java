package pc27737u202114790.eb7737u202312348.charging.domain.events;

import pc27737u202114790.eb7737u202312348.shared.domain.model.valueobjects.Energy;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Domain event raised after a charging session has received its generated identifier.
 *
 * @param stationId the station that owns the session
 * @param sessionId the generated session identifier
 * @param requestedEnergy the energy to reserve
 * @param requestedAt the request time recorded by the session
 * @author BL4Z3K4D
 */
public record ChargingSessionCreatedEvent(
        Long stationId,
        Long sessionId,
        Energy requestedEnergy,
        LocalDateTime requestedAt) {

    /**
     * Validates all event data required to apply the station reservation.
     */
    public ChargingSessionCreatedEvent {
        Objects.requireNonNull(stationId, "Station id is required");
        Objects.requireNonNull(sessionId, "Session id is required");
        Objects.requireNonNull(requestedEnergy, "Requested energy is required");
        Objects.requireNonNull(requestedAt, "Requested time is required");
        if (stationId <= 0 || sessionId <= 0) {
            throw new IllegalArgumentException("Station and session ids must be positive");
        }
    }
}
