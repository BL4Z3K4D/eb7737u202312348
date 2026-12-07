package pc27737u202114790.eb7737u202312348.charging.infrastructure.persistence.jpa.entities;

import pc27737u202114790.eb7737u202312348.shared.domain.model.valueobjects.EnergyUnit;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.persistence.Version;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * JPA persistence representation of a charging station.
 *
 * @author BL4Z3K4D
 */
@Entity
@Table(
        name = "charging_stations",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_charging_stations_station_code",
                columnNames = "station_code"))
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ChargingStationEntity extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "station_code", nullable = false, length = 9)
    private String stationCode;

    @Column(name = "location_code", nullable = false)
    private String locationCode;

    @Column(name = "available_energy_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal availableEnergyAmount;

    @Enumerated(EnumType.STRING)
    @Column(name = "available_energy_unit", nullable = false, length = 3)
    private EnergyUnit availableEnergyUnit;

    @Column(name = "active_session_id")
    private Long activeSessionId;

    @Version
    @Setter(AccessLevel.NONE)
    @Column(name = "version", nullable = false)
    private Long version;

    /**
     * Initializes a new persistence entity from aggregate state.
     *
     * @param stationCode the unique station code
     * @param locationCode the station location code
     * @param availableEnergyAmount available energy amount
     * @param availableEnergyUnit available energy unit
     * @param activeSessionId occupying session ID, or {@code null}
     */
    public ChargingStationEntity(
            String stationCode,
            String locationCode,
            BigDecimal availableEnergyAmount,
            EnergyUnit availableEnergyUnit,
            Long activeSessionId) {
        this.stationCode = stationCode;
        this.locationCode = locationCode;
        this.availableEnergyAmount = availableEnergyAmount;
        this.availableEnergyUnit = availableEnergyUnit;
        this.activeSessionId = activeSessionId;
    }
}
