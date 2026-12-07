package pc27737u202114790.eb7737u202312348.charging.interfaces.rest.resources;

import pc27737u202114790.eb7737u202312348.charging.application.services.RegisterChargingSessionService;
import pc27737u202114790.eb7737u202312348.charging.interfaces.rest.dto.request.RegisterChargingSessionRequest;
import pc27737u202114790.eb7737u202312348.charging.interfaces.rest.dto.response.ChargingSessionResponse;
import pc27737u202114790.eb7737u202312348.charging.interfaces.rest.transform.ChargingSessionAssembler;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

/**
 * REST resource for registering charging sessions.
 *
 * @author BL4Z3K4D
 */
@RestController
@RequestMapping("/api/v1/charging-sessions")
public class ChargingSessionsResource {

    private final RegisterChargingSessionService registerChargingSessionService;
    private final ChargingSessionAssembler chargingSessionAssembler;

    /**
     * Creates the resource.
     *
     * @param registerChargingSessionService transactional registration use case
     * @param chargingSessionAssembler REST/domain object mapper
     */
    public ChargingSessionsResource(
            RegisterChargingSessionService registerChargingSessionService,
            ChargingSessionAssembler chargingSessionAssembler) {
        this.registerChargingSessionService = Objects.requireNonNull(
                registerChargingSessionService, "Registration service is required");
        this.chargingSessionAssembler = Objects.requireNonNull(
                chargingSessionAssembler, "Charging session assembler is required");
    }

    /**
     * Registers a charging session and returns only after the transactional use case commits.
     *
     * @param request registration request body
     * @return HTTP 201 and the persisted session response
     */
    @PostMapping
    public ResponseEntity<ChargingSessionResponse> register(
            @RequestBody RegisterChargingSessionRequest request) {
        var session = chargingSessionAssembler.toDomain(request);
        var registeredSession = registerChargingSessionService.register(session);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(chargingSessionAssembler.toResponse(registeredSession));
    }
}
