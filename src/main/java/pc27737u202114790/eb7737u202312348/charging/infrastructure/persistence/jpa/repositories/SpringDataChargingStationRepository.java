package pc27737u202114790.eb7737u202312348.charging.infrastructure.persistence.jpa.repositories;

import pc27737u202114790.eb7737u202312348.charging.infrastructure.persistence.jpa.entities.ChargingStationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data repository for charging station persistence entities.
 *
 * @author BL4Z3K4D
 */
public interface SpringDataChargingStationRepository extends JpaRepository<ChargingStationEntity, Long> {
}
