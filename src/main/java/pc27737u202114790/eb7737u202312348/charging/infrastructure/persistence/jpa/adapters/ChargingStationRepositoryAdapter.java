package pc27737u202114790.eb7737u202312348.charging.infrastructure.persistence.jpa.adapters;

import pc27737u202114790.eb7737u202312348.charging.application.exceptions.ChargingStationNotFoundException;
import pc27737u202114790.eb7737u202312348.charging.application.exceptions.ConcurrentReservationException;
import pc27737u202114790.eb7737u202312348.charging.domain.model.aggregates.ChargingStation;
import pc27737u202114790.eb7737u202312348.charging.domain.repositories.ChargingStationRepository;
import pc27737u202114790.eb7737u202312348.charging.infrastructure.persistence.jpa.entities.ChargingStationEntity;
import pc27737u202114790.eb7737u202312348.charging.infrastructure.persistence.jpa.repositories.SpringDataChargingStationRepository;
import pc27737u202114790.eb7737u202312348.shared.domain.model.valueobjects.Energy;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.Objects;
import java.util.List;

/**
 * Maps charging station aggregates to and from JPA entities.
 *
 * @author BL4Z3K4D
 */
@Repository
public class ChargingStationRepositoryAdapter implements ChargingStationRepository {

    private final SpringDataChargingStationRepository jpaRepository;

    /**
     * Creates the adapter.
     *
     * @param jpaRepository Spring Data repository for station entities
     */
    public ChargingStationRepositoryAdapter(SpringDataChargingStationRepository jpaRepository) {
        this.jpaRepository = Objects.requireNonNull(jpaRepository, "JPA repository is required");
    }

    /**
     * Reads a station and maps its persisted fields to a domain aggregate.
     *
     * @param stationId station identifier
     * @return the aggregate if found
     */
    @Override
    public Optional<ChargingStation> findById(Long stationId) {
        return jpaRepository.findById(stationId).map(this::toDomain);
    }

    /**
     * Reads and maps every persisted charging station.
     *
     * @return all station aggregates
     */
    @Override
    @Transactional(readOnly = true)
    public List<ChargingStation> findAll() {
        return jpaRepository.findAll().stream()
                .map(this::toDomain)
                .toList();
    }

    /**
     * Updates the managed entity loaded in the current transaction and flushes its original
     * {@code @Version} value for optimistic locking.
     *
     * @param station updated aggregate state
     * @return the persisted aggregate state
     * @throws ChargingStationNotFoundException if the station was deleted
     * @throws ConcurrentReservationException if another transaction changed the station
     */
    @Override
    @Transactional(propagation = Propagation.MANDATORY)
    public ChargingStation save(ChargingStation station) {
        ChargingStationEntity entity = jpaRepository.findById(station.getId())
                .orElseThrow(() -> new ChargingStationNotFoundException(station.getId()));

        entity.setAvailableEnergyAmount(station.getAvailableEnergy().amount());
        entity.setAvailableEnergyUnit(station.getAvailableEnergy().unit());
        entity.setActiveSessionId(station.getActiveSessionId());

        try {
            return toDomain(jpaRepository.saveAndFlush(entity));
        } catch (OptimisticLockingFailureException exception) {
            throw new ConcurrentReservationException(station.getId(), exception);
        }
    }

    private ChargingStation toDomain(ChargingStationEntity entity) {
        return new ChargingStation(
                entity.getId(),
                entity.getStationCode(),
                entity.getLocationCode(),
                new Energy(entity.getAvailableEnergyAmount(), entity.getAvailableEnergyUnit()),
                entity.getActiveSessionId());
    }
}
