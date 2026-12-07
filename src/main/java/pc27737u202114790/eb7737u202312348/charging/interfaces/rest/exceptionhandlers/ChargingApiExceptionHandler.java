package pc27737u202114790.eb7737u202312348.charging.interfaces.rest.exceptionhandlers;

import pc27737u202114790.eb7737u202312348.charging.application.exceptions.ChargingStationConflictException;
import pc27737u202114790.eb7737u202312348.charging.application.exceptions.ChargingStationNotFoundException;
import pc27737u202114790.eb7737u202312348.charging.application.exceptions.ConcurrentReservationException;
import pc27737u202114790.eb7737u202312348.charging.domain.exceptions.EnergyUnitMismatchException;
import pc27737u202114790.eb7737u202312348.charging.domain.exceptions.InsufficientAvailableEnergyException;
import pc27737u202114790.eb7737u202312348.charging.interfaces.rest.dto.response.ApiErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

/**
 * Converts charging API failures to the documented status/message response shape.
 *
 * @author BL4Z3K4D
 */
@RestControllerAdvice(basePackages = "pc27737u202114790.eb7737u202312348.charging.interfaces.rest")
public class ChargingApiExceptionHandler {

    /**
     * Handles invalid request payloads and domain validation failures.
     *
     * @param exception invalid request failure
     * @return HTTP 400 response
     */
    @ExceptionHandler({
            HttpMessageNotReadableException.class,
            MethodArgumentTypeMismatchException.class,
            IllegalArgumentException.class
    })
    public ResponseEntity<ApiErrorResponse> handleBadRequest(Exception exception) {
        return error(HttpStatus.BAD_REQUEST, "Invalid request.");
    }

    /**
     * Handles requests for unknown charging stations.
     *
     * @param exception missing station failure
     * @return HTTP 404 response
     */
    @ExceptionHandler(ChargingStationNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleNotFound(ChargingStationNotFoundException exception) {
        return error(HttpStatus.NOT_FOUND, "Charging station not found.");
    }

    /**
     * Handles unavailable stations and concurrent reservation conflicts.
     *
     * @param exception conflict failure
     * @return HTTP 409 response
     */
    @ExceptionHandler({
            ChargingStationConflictException.class,
            ConcurrentReservationException.class
    })
    public ResponseEntity<ApiErrorResponse> handleConflict(RuntimeException exception) {
        return error(HttpStatus.CONFLICT, "Charging station is unavailable.");
    }

    /**
     * Handles incompatible energy units and insufficient available energy.
     *
     * @param exception energy reservation failure
     * @return HTTP 422 response
     */
    @ExceptionHandler({
            EnergyUnitMismatchException.class,
            InsufficientAvailableEnergyException.class
    })
    public ResponseEntity<ApiErrorResponse> handleUnprocessable(RuntimeException exception) {
        String message = exception instanceof InsufficientAvailableEnergyException
                ? "Insufficient available energy."
                : "Requested energy unit does not match station unit.";
        return error(HttpStatus.UNPROCESSABLE_ENTITY, message);
    }

    private static ResponseEntity<ApiErrorResponse> error(HttpStatus status, String message) {
        return ResponseEntity.status(status).body(new ApiErrorResponse(status.value(), message));
    }
}
