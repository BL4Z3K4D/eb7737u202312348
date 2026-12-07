package pc27737u202114790.eb7737u202312348.charging.interfaces.rest.dto.response;

import pc27737u202114790.eb7737u202312348.charging.domain.model.aggregates.SessionStatus;
import pc27737u202114790.eb7737u202312348.shared.domain.model.valueobjects.Energy;

import java.time.LocalDateTime;

/**
 * Public representation of a registered charging session.
 *
 * @param id generated session identifier
 * @param stationId station identifier
 * @param vehiclePlate vehicle plate
 * @param requestedEnergy requested energy
 * @param requestedAt request timestamp
 * @param sessionStatus initial or current session status
 * @author BL4Z3K4D
 */
public record ChargingSessionResponse(
        Long id,
        Long stationId,
        String vehiclePlate,
        Energy requestedEnergy,
        LocalDateTime requestedAt,
        SessionStatus sessionStatus) {
}
