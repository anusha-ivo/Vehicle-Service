package com.vehiclemanagement.vehicle.service;



import com.vehiclemanagement.vehicle.dto.VehicleRequest;
import com.vehiclemanagement.vehicle.dto.VehicleResponse;
import com.vehiclemanagement.vehicle.entity.Vehicle;
import com.vehiclemanagement.vehicle.exception.VehicleException;
import com.vehiclemanagement.vehicle.repository.VehicleRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleService {

    private final VehicleRepository repository;

    public VehicleService(VehicleRepository repository) {
        this.repository = repository;
    }


    public VehicleResponse createVehicle(VehicleRequest request) {

        Vehicle vehicle = mapToEntity(request);

        Long id = repository.createVehicle(vehicle);
        vehicle.setId(id);

        return mapToResponse(vehicle);
    }


    public List<VehicleResponse> getAllVehicles() {
        return repository.getAllVehicles()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }


    public VehicleResponse getVehicleById(Long id) {
        Vehicle vehicle = repository.getVehicleById(id)
                .orElseThrow(() -> new VehicleException(
                        "Vehicle not found with id: " + id,
                        "NOT_FOUND",
                        HttpStatus.NOT_FOUND,
                        "VEHICLE_NOT_FOUND"
                ));

        return mapToResponse(vehicle);
    }


    public VehicleResponse updateVehicle(Long id, VehicleRequest request) {

        Vehicle existing = repository.getVehicleById(id)
                .orElseThrow(() -> new VehicleException(
                        "Vehicle not found with id: " + id,
                        "NOT_FOUND",
                        HttpStatus.NOT_FOUND,
                        "VEHICLE_NOT_FOUND"
                ));

        updateEntity(existing, request);

        int rows = repository.updateVehicle(existing);

        if (rows == 0) {
            throw new VehicleException(
                    "Vehicle not found with id: " + id,
                    "NOT_FOUND",
                    HttpStatus.NOT_FOUND,
                    "VEHICLE_NOT_FOUND"
            );
        }

        return mapToResponse(existing);
    }

    public void deleteVehicle(Long id) {

        int rows = repository.deleteVehicle(id);

        if (rows == 0) {
            throw new VehicleException(
                    "Vehicle not found with id: " + id,
                    "NOT_FOUND",
                    HttpStatus.NOT_FOUND,
                    "VEHICLE_NOT_FOUND"
            );
        }
    }



    private Vehicle mapToEntity(VehicleRequest request) {//here just dto->entity bu id generated only after insert
        Vehicle v = new Vehicle();
        v.setMake(request.getMake());
        v.setModel(request.getModel());
        v.setYear(request.getYear());
        v.setPrice(request.getPrice());
        v.setAvailable(request.getAvailable());
        return v;
    }

    private void updateEntity(Vehicle v, VehicleRequest request) {
        v.setMake(request.getMake());
        v.setModel(request.getModel());
        v.setYear(request.getYear());
        v.setPrice(request.getPrice());
        v.setAvailable(request.getAvailable());
    }

    private VehicleResponse mapToResponse(Vehicle v) {
        VehicleResponse res = new VehicleResponse();
        res.setId(v.getId());
        res.setMake(v.getMake());
        res.setModel(v.getModel());
        res.setYear(v.getYear());
        res.setPrice(v.getPrice());
        res.setAvailable(v.getAvailable());
        return res;
    }
}
