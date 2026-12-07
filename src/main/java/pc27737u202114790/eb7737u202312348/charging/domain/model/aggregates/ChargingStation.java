package pc27737u202114790.eb7737u202312348.charging.domain.model.aggregates;

import pc27737u202114790.eb7737u202312348.shared.domain.model.valueobjects.Energy;
import lombok.Getter;

import java.util.Objects;
import java.util.regex.Pattern;

/**
 * Aggregate root that represents a station with a single charging connector.
 *
 * @author BL4Z3K4D
 */
@Getter
public class ChargingStation {

    private static final Pattern STATION_CODE_PATTERN = Pattern.compile("EM-[0-9]{6}");

    private final Long id;
    private final String stationCode;
    private final String locationCode;
    private final Energy availableEnergy;
    private final Long activeSessionId;

    /**
     * Creates a charging station with the specified connector occupancy.
     *
     * @param id the positive station identifier, or {@code null} before persistence
     * @param stationCode the unique code in EM-XXXXXX format
     * @param locationCode the station's location code
     * @param availableEnergy the energy available for new reservations
     * @param activeSessionId the occupying session identifier, or {@code null}
     * @throws IllegalArgumentException if an identifier or station code is invalid
     * @throws NullPointerException if a required attribute is missing
     */
    public ChargingStation(
            Long id,
            String stationCode,
            String locationCode,
            Energy availableEnergy,
            Long activeSessionId) {
        this.id = id == null ? null : requirePositive(id, "Station id must be positive");
        this.stationCode = Objects.requireNonNull(stationCode, "Station code is required");
        if (!STATION_CODE_PATTERN.matcher(stationCode).matches()) {
            throw new IllegalArgumentException("Station code must match EM-XXXXXX");
        }
        this.locationCode = requireText(locationCode, "Location code is required");
        this.availableEnergy = Objects.requireNonNull(availableEnergy, "Available energy is required");
        this.activeSessionId = activeSessionId == null
                ? null
                : requirePositive(activeSessionId, "Active session id must be positive");
    }

    /**
     * Creates a charging station whose connector is initially unoccupied.
     *
     * @param id the positive station identifier, or {@code null} before persistence
     * @param stationCode the unique code in EM-XXXXXX format
     * @param locationCode the station's location code
     * @param availableEnergy the energy available for new reservations
     */
    public ChargingStation(Long id, String stationCode, String locationCode, Energy availableEnergy) {
        this(id, stationCode, locationCode, availableEnergy, null);
    }

    /**
     * Creates a new station without an identifier, ready for persistence to assign its primary key.
     * The connector is initially unoccupied.
     *
     * @param stationCode the unique code in EM-XXXXXX format
     * @param locationCode the station's location code
     * @param availableEnergy the energy available for new reservations
     * @return a new station with a {@code null} ID and no active session
     */
    public static ChargingStation create(
            String stationCode,
            String locationCode,
            Energy availableEnergy) {
        return new ChargingStation(null, stationCode, locationCode, availableEnergy);
    }

    /**
     * Calculates station availability from its energy and connector occupancy.
     *
     * @return {@code AVAILABLE} only when energy is positive and the connector is free
     */
    public ChargingStationStatus getStationStatus() {
        return availableEnergy.amount().signum() > 0 && activeSessionId == null
                ? ChargingStationStatus.AVAILABLE
                : ChargingStationStatus.UNAVAILABLE;
    }

    /**
     * Checks whether this station can accept a charging reservation.
     *
     * @return {@code true} only when the calculated station status is {@code AVAILABLE}
     */
    public boolean isEligibleForCharging() {
        return getStationStatus() == ChargingStationStatus.AVAILABLE;
    }

    private static Long requirePositive(Long value, String message) {
        Objects.requireNonNull(value, message);
        if (value <= 0) {
            throw new IllegalArgumentException(message);
        }
        return value;
    }

    private static String requireText(String value, String message) {
        Objects.requireNonNull(value, message);
        if (value.isBlank()) {
            throw new IllegalArgumentException(message);
        }
        return value;
    }
}
