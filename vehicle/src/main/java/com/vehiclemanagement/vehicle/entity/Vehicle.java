package com.vehiclemanagement.vehicle.entity;




import lombok.Data;

import java.math.BigDecimal;

@Data
public class Vehicle {

    private Long id;
    private String make;
    private String model;
    private Integer year;
    private BigDecimal price;
    private Boolean available;
}