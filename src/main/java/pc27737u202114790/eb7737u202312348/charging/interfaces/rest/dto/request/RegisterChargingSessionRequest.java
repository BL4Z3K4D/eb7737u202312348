package pc27737u202114790.eb7737u202312348.charging.interfaces.rest.dto.request;

import pc27737u202114790.eb7737u202312348.shared.domain.model.valueobjects.Energy;

import java.time.LocalDateTime;

/**
 * Request body for registering a charging session.
 *
 * @param stationId station identifier
 * @param vehiclePlate vehicle plate
 * @param requestedEnergy requested energy
 * @param requestedAt request timestamp
 * @author BL4Z3K4D
 */
public record RegisterChargingSessionRequest(
        Long stationId,
        String vehiclePlate,
        Energy requestedEnergy,
        LocalDateTime requestedAt) {

    /**
     * Rejects requests that omit required fields.
     */
    public RegisterChargingSessionRequest {
        if (stationId == null || vehiclePlate == null || requestedEnergy == null || requestedAt == null) {
            throw new IllegalArgumentException("Required charging session fields must be provided");
        }
    }
}
