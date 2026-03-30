package com.vehiclemanagement.vehicle.controller;



import com.vehiclemanagement.vehicle.dto.VehicleRequest;
import com.vehiclemanagement.vehicle.dto.VehicleResponse;
import com.vehiclemanagement.vehicle.service.VehicleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }


    @PostMapping
    public ResponseEntity<VehicleResponse> createVehicle(
            @RequestHeader(value = "x-conversation-id", required = false)
            String conversationId,
            @Valid @RequestBody VehicleRequest request) {

        VehicleResponse response = vehicleService.createVehicle(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    @GetMapping("/{vehicleId}")
    public ResponseEntity<VehicleResponse> getVehicle(
            @RequestHeader(value = "x-conversation-id", required = false)
            String conversationId,
            @PathVariable Long vehicleId) {

        return ResponseEntity.ok(
                vehicleService.getVehicleById(vehicleId)
        );
    }


    @GetMapping
    public ResponseEntity<?> getAllVehicles(
            @RequestHeader(value = "x-conversation-id", required = false)
            String conversationId) {

        return ResponseEntity.ok(
                vehicleService.getAllVehicles()
        );
    }


    @PutMapping("/{vehicleId}")
    public ResponseEntity<VehicleResponse> updateVehicle(
            @RequestHeader(value = "x-conversation-id", required = false)
            String conversationId,
            @PathVariable Long vehicleId,
            @Valid @RequestBody VehicleRequest request) {

        VehicleResponse updatedVehicle =
                vehicleService.updateVehicle(vehicleId, request);

        return ResponseEntity.ok(updatedVehicle);
    }


    @DeleteMapping("/{vehicleId}")
    public ResponseEntity<Void> deleteVehicle(
            @RequestHeader(value = "x-conversation-id", required = false)
            String conversationId,
            @PathVariable Long vehicleId) {

        vehicleService.deleteVehicle(vehicleId);

        return ResponseEntity.noContent().build();
    }
}
