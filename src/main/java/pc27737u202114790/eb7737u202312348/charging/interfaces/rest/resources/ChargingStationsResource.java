package pc27737u202114790.eb7737u202312348.charging.interfaces.rest.resources;

import pc27737u202114790.eb7737u202312348.charging.application.services.GetChargingStationsService;
import pc27737u202114790.eb7737u202312348.charging.interfaces.rest.dto.response.ChargingStationResponse;
import pc27737u202114790.eb7737u202312348.charging.interfaces.rest.transform.ChargingStationAssembler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Objects;

/**
 * REST resource for querying charging stations.
 *
 * @author BL4Z3K4D
 */
@RestController
@RequestMapping("/api/v1/charging-stations")
public class ChargingStationsResource {

    private final GetChargingStationsService getChargingStationsService;
    private final ChargingStationAssembler chargingStationAssembler;

    /**
     * Creates the resource.
     *
     * @param getChargingStationsService station catalog query use case
     * @param chargingStationAssembler REST/domain object mapper
     */
    public ChargingStationsResource(
            GetChargingStationsService getChargingStationsService,
            ChargingStationAssembler chargingStationAssembler) {
        this.getChargingStationsService = Objects.requireNonNull(
                getChargingStationsService, "Charging station query service is required");
        this.chargingStationAssembler = Objects.requireNonNull(
                chargingStationAssembler, "Charging station assembler is required");
    }

    /**
     * Returns all stations with their calculated availability status.
     *
     * @return HTTP 200 and all station responses
     */
    @GetMapping
    public List<ChargingStationResponse> getAll() {
        return getChargingStationsService.getAll().stream()
                .map(chargingStationAssembler::toResponse)
                .toList();
    }
}
