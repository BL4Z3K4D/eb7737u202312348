package pc27737u202114790.eb7737u202312348.charging.domain.repositories;

import pc27737u202114790.eb7737u202312348.charging.domain.model.aggregates.ChargingSession;

/**
 * Domain repository port for persisting charging session aggregates.
 *
 * @author BL4Z3K4D
 */
public interface ChargingSessionRepository {

    /**
     * Persists a new session and returns it with the generated identifier.
     *
     * @param session the valid, pending session to save
     * @return the saved session with its persistence-generated ID
     */
    ChargingSession save(ChargingSession session);
}
