package pc27737u202114790.eb7737u202312348.charging.infrastructure.persistence.jpa.entities;

import pc27737u202114790.eb7737u202312348.charging.domain.model.aggregates.SessionStatus;
import pc27737u202114790.eb7737u202312348.shared.domain.model.valueobjects.EnergyUnit;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * JPA persistence representation of a charging session.
 *
 * @author BL4Z3K4D
 */
@Entity
@Table(name = "charging_sessions")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ChargingSessionEntity extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "station_id", nullable = false)
    private Long stationId;

    @Column(name = "vehicle_plate", nullable = false, length = 6)
    private String vehiclePlate;

    @Column(name = "requested_energy_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal requestedEnergyAmount;

    @Enumerated(EnumType.STRING)
    @Column(name = "requested_energy_unit", nullable = false, length = 3)
    private EnergyUnit requestedEnergyUnit;

    @Enumerated(EnumType.STRING)
    @Column(name = "session_status", nullable = false, length = 9)
    private SessionStatus sessionStatus;

    @Column(name = "requested_at", nullable = false)
    private LocalDateTime requestedAt;

    /**
     * Initializes a new persistence entity from aggregate state.
     *
     * @param stationId associated station identifier
     * @param vehiclePlate the requesting vehicle's plate
     * @param requestedEnergyAmount energy amount
     * @param requestedEnergyUnit energy unit
     * @param sessionStatus initial session status
     * @param requestedAt request timestamp
     */
    public ChargingSessionEntity(
            Long stationId,
            String vehiclePlate,
            BigDecimal requestedEnergyAmount,
            EnergyUnit requestedEnergyUnit,
            SessionStatus sessionStatus,
            LocalDateTime requestedAt) {
        this.stationId = stationId;
        this.vehiclePlate = vehiclePlate;
        this.requestedEnergyAmount = requestedEnergyAmount;
        this.requestedEnergyUnit = requestedEnergyUnit;
        this.sessionStatus = sessionStatus;
        this.requestedAt = requestedAt;
    }
}
