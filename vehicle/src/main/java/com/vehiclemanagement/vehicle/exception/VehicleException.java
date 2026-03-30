package com.vehiclemanagement.vehicle.exception;



import lombok.Data;
import org.springframework.http.HttpStatus;

@Data
public class VehicleException extends RuntimeException {

    private final String label;
    private final HttpStatus status;
    private final String errorCode;

    public VehicleException(String message,
                            String label,
                            HttpStatus status,
                            String errorCode) {
        super(message);
        this.label = label;
        this.status = status;
        this.errorCode = errorCode;
    }
}