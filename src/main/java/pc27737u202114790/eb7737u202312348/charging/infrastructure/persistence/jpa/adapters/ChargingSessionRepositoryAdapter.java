package pc27737u202114790.eb7737u202312348.charging.infrastructure.persistence.jpa.adapters;

import pc27737u202114790.eb7737u202312348.charging.domain.model.aggregates.ChargingSession;
import pc27737u202114790.eb7737u202312348.charging.domain.repositories.ChargingSessionRepository;
import pc27737u202114790.eb7737u202312348.charging.infrastructure.persistence.jpa.entities.ChargingSessionEntity;
import pc27737u202114790.eb7737u202312348.charging.infrastructure.persistence.jpa.repositories.SpringDataChargingSessionRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

/**
 * Maps charging session aggregates to JPA entities and persists new sessions.
 *
 * @author BL4Z3K4D
 */
@Repository
public class ChargingSessionRepositoryAdapter implements ChargingSessionRepository {

    private final SpringDataChargingSessionRepository jpaRepository;

    /**
     * Creates the adapter.
     *
     * @param jpaRepository Spring Data repository for session entities
     */
    public ChargingSessionRepositoryAdapter(SpringDataChargingSessionRepository jpaRepository) {
        this.jpaRepository = Objects.requireNonNull(jpaRepository, "JPA repository is required");
    }

    /**
     * Persists the session and returns it with the generated identifier.
     *
     * @param session the valid session aggregate
     * @return persisted session with generated ID
     */
    @Override
    @Transactional(propagation = Propagation.MANDATORY)
    public ChargingSession save(ChargingSession session) {
        ChargingSessionEntity entity = new ChargingSessionEntity(
                session.getStationId(),
                session.getVehiclePlate(),
                session.getRequestedEnergy().amount(),
                session.getRequestedEnergy().unit(),
                session.getSessionStatus(),
                session.getRequestedAt());
        ChargingSessionEntity savedEntity = jpaRepository.saveAndFlush(entity);
        return session.withId(savedEntity.getId());
    }
}
