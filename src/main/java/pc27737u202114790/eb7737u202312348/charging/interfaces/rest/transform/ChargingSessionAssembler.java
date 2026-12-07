package pc27737u202114790.eb7737u202312348.charging.interfaces.rest.transform;

import pc27737u202114790.eb7737u202312348.charging.domain.model.aggregates.ChargingSession;
import pc27737u202114790.eb7737u202312348.charging.interfaces.rest.dto.request.RegisterChargingSessionRequest;
import pc27737u202114790.eb7737u202312348.charging.interfaces.rest.dto.response.ChargingSessionResponse;
import org.springframework.stereotype.Component;

/**
 * Maps charging session REST resources to and from domain aggregates.
 *
 * @author BL4Z3K4D
 */
@Component
public class ChargingSessionAssembler {

    /**
     * Maps a registration request to service arguments.
     *
     * @param request registration request
     * @return an unpersisted session aggregate
     */
    public ChargingSession toDomain(RegisterChargingSessionRequest request) {
        return ChargingSession.create(
                request.stationId(),
                request.vehiclePlate(),
                request.requestedEnergy(),
                request.requestedAt());
    }

    /**
     * Maps a persisted session aggregate to its public response representation.
     *
     * @param session persisted session
     * @return session response without audit fields
     */
    public ChargingSessionResponse toResponse(ChargingSession session) {
        return new ChargingSessionResponse(
                session.getId(),
                session.getStationId(),
                session.getVehiclePlate(),
                session.getRequestedEnergy(),
                session.getRequestedAt(),
                session.getSessionStatus());
    }
}
