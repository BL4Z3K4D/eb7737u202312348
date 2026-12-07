package pc27737u202114790.eb7737u202312348.charging.infrastructure.persistence.jpa.repositories;

import pc27737u202114790.eb7737u202312348.charging.infrastructure.persistence.jpa.entities.ChargingSessionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data repository for charging session persistence entities.
 *
 * @author BL4Z3K4D
 */
public interface SpringDataChargingSessionRepository extends JpaRepository<ChargingSessionEntity, Long> {
}
