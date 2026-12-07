package pc27737u202114790.eb7737u202312348.charging.application.services;

import pc27737u202114790.eb7737u202312348.charging.application.exceptions.ChargingStationNotFoundException;
import pc27737u202114790.eb7737u202312348.charging.application.exceptions.ChargingStationConflictException;
import pc27737u202114790.eb7737u202312348.charging.domain.exceptions.ChargingStationUnavailableException;
import pc27737u202114790.eb7737u202312348.charging.domain.events.ChargingSessionCreatedEvent;
import pc27737u202114790.eb7737u202312348.charging.domain.model.aggregates.ChargingStation;
import pc27737u202114790.eb7737u202312348.charging.domain.repositories.ChargingStationRepository;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

/**
 * Synchronously applies the station reservation when a session is created.
 *
 * @author BL4Z3K4D
 */
@Component
public class ChargingSessionCreatedEventHandler {

    private final ChargingStationRepository chargingStationRepository;

    /**
     * Creates the handler with its charging station repository port.
     *
     * @param chargingStationRepository repository used to load and update stations
     */
    public ChargingSessionCreatedEventHandler(ChargingStationRepository chargingStationRepository) {
        this.chargingStationRepository = Objects.requireNonNull(
                chargingStationRepository, "Charging station repository is required");
    }

    /**
     * Revalidates the station and applies the session reservation within the publisher's transaction.
     *
     * @param event the event carrying the persisted session details
     * @throws ChargingStationNotFoundException if the station no longer exists
     */
    @EventListener
    @Transactional(propagation = Propagation.MANDATORY, rollbackFor = Exception.class)
    public void handle(ChargingSessionCreatedEvent event) {
        ChargingStation station = chargingStationRepository.findById(event.stationId())
                .orElseThrow(() -> new ChargingStationNotFoundException(event.stationId()));

        if (Objects.equals(station.getActiveSessionId(), event.sessionId())) {
            return;
        }

        ChargingStation reservedStation;
        try {
            reservedStation = station.reserveEnergy(event.sessionId(), event.requestedEnergy());
        } catch (ChargingStationUnavailableException exception) {
            throw new ChargingStationConflictException(event.stationId());
        }
        chargingStationRepository.save(reservedStation);
    }
}
