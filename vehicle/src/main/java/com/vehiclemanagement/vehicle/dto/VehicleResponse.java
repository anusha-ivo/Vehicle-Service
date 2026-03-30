package com.vehiclemanagement.vehicle.dto;




import lombok.Data;

import java.math.BigDecimal;

@Data
public class VehicleResponse {

    private Long id;
    private String make;
    private String model;
    private Integer year;
    private BigDecimal price;
    private Boolean available;
}