package pc27737u202114790.eb7737u202312348.shared.domain.model.valueobjects;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Immutable value object that represents a non-negative energy amount.
 *
 * @param amount the amount, representable as DECIMAL(15,2)
 * @param unit the unit of measurement
 * @author BL4Z3K4D
 */
public record Energy(BigDecimal amount, EnergyUnit unit) {

    private static final BigDecimal MAX_AMOUNT = new BigDecimal("9999999999999.99");

    /**
     * Validates the amount and unit without rounding the supplied value.
     *
     * @throws IllegalArgumentException if the amount is negative, has more than two
     *                                  significant decimal places, or exceeds DECIMAL(15,2),
     *                                  or if the unit is missing
     */
    public Energy {
        Objects.requireNonNull(amount, "Energy amount is required");
        Objects.requireNonNull(unit, "Energy unit is required");

        BigDecimal normalizedAmount = amount.stripTrailingZeros();
        if (amount.signum() < 0
                || normalizedAmount.scale() > 2
                || amount.compareTo(MAX_AMOUNT) > 0) {
            throw new IllegalArgumentException(
                    "Energy amount must be non-negative and representable as DECIMAL(15,2)");
        }
    }

    /**
     * Subtracts energy expressed in the same unit.
     *
     * @param energy the amount to subtract
     * @return a new energy value containing the difference
     * @throws IllegalArgumentException if units differ or the result is negative
     */
    public Energy subtract(Energy energy) {
        Objects.requireNonNull(energy, "Energy to subtract is required");
        if (unit != energy.unit) {
            throw new IllegalArgumentException("Energy units must match");
        }
        return new Energy(amount.subtract(energy.amount), unit);
    }

    /**
     * Compares amounts numerically, independent of their BigDecimal scale.
     *
     * @param other the value to compare
     * @return whether both energy values have the same amount and unit
     */
    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Energy energy)) {
            return false;
        }
        return unit == energy.unit && amount.compareTo(energy.amount) == 0;
    }

    /**
     * Creates a hash consistent with scale-independent amount equality.
     *
     * @return the hash code for this energy value
     */
    @Override
    public int hashCode() {
        return Objects.hash(amount.stripTrailingZeros(), unit);
    }
}
