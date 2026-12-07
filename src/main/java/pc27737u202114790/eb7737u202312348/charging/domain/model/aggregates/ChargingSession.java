package pc27737u202114790.eb7737u202312348.charging.domain.model.aggregates;

import pc27737u202114790.eb7737u202312348.shared.domain.model.valueobjects.Energy;
import lombok.Getter;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Objects;
import java.util.regex.Pattern;

/**
 * Aggregate root representing a vehicle's energy reservation at a station.
 *
 * @author BL4Z3K4D
 */
@Getter
public class ChargingSession {

    private static final Pattern VEHICLE_PLATE_PATTERN = Pattern.compile("[A-Z]{3}[0-9]{3}");
    private static final ZoneId LIMA_ZONE = ZoneId.of("America/Lima");

    private final Long id;
    private final Long stationId;
    private final String vehiclePlate;
    private final Energy requestedEnergy;
    private final SessionStatus sessionStatus;
    private final LocalDateTime requestedAt;

    /**
     * Creates a charging session, allowing a null ID for a new, not-yet-persisted session.
     *
     * @param id the persisted session ID, or {@code null} before persistence
     * @param stationId the positive ID of the associated station
     * @param vehiclePlate the vehicle plate in three-letter, three-digit format
     * @param requestedEnergy the strictly positive requested energy
     * @param sessionStatus the lifecycle status
     * @param requestedAt the request time in the Lima time zone, not in the future
     * @throws IllegalArgumentException if any value violates the session constraints
     * @throws NullPointerException if a required value is missing
     */
    public ChargingSession(
            Long id,
            Long stationId,
            String vehiclePlate,
            Energy requestedEnergy,
            SessionStatus sessionStatus,
            LocalDateTime requestedAt) {
        this.id = id == null ? null : requirePositive(id, "Session id must be positive");
        this.stationId = requirePositive(stationId, "Station id must be positive");
        this.vehiclePlate = Objects.requireNonNull(vehiclePlate, "Vehicle plate is required");
        if (!VEHICLE_PLATE_PATTERN.matcher(vehiclePlate).matches()) {
            throw new IllegalArgumentException("Vehicle plate must match three uppercase letters and three digits");
        }
        this.requestedEnergy = Objects.requireNonNull(requestedEnergy, "Requested energy is required");
        if (requestedEnergy.amount().signum() <= 0) {
            throw new IllegalArgumentException("Requested energy must be greater than zero");
        }
        this.sessionStatus = Objects.requireNonNull(sessionStatus, "Session status is required");
        this.requestedAt = Objects.requireNonNull(requestedAt, "Requested time is required");
        if (requestedAt.isAfter(LocalDateTime.now(LIMA_ZONE))) {
            throw new IllegalArgumentException("Requested time must not be in the future");
        }
    }

    /**
     * Creates a new pending session before its persistence identifier is generated.
     *
     * @param stationId the positive ID of the associated station
     * @param vehiclePlate the vehicle plate in three-letter, three-digit format
     * @param requestedEnergy the strictly positive requested energy
     * @param requestedAt the request time in the Lima time zone, not in the future
     * @return a new session with status {@code PENDING} and no persistence ID
     */
    public static ChargingSession create(
            Long stationId,
            String vehiclePlate,
            Energy requestedEnergy,
            LocalDateTime requestedAt) {
        return new ChargingSession(
                null,
                stationId,
                vehiclePlate,
                requestedEnergy,
                SessionStatus.PENDING,
                requestedAt);
    }

    /**
     * Returns this session with the generated persistence identifier.
     *
     * @param generatedId the positive identifier assigned during persistence
     * @return a copy of this session containing the generated ID
     */
    public ChargingSession withId(Long generatedId) {
        return new ChargingSession(
                generatedId,
                stationId,
                vehiclePlate,
                requestedEnergy,
                sessionStatus,
                requestedAt);
    }

    private static Long requirePositive(Long value, String message) {
        Objects.requireNonNull(value, message);
        if (value <= 0) {
            throw new IllegalArgumentException(message);
        }
        return value;
    }
}
