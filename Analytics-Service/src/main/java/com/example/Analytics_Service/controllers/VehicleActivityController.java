package com.example.Analytics_Service.controllers;

import com.example.Analytics_Service.dtos.VehicleActivityResponseDTO;
import com.example.Analytics_Service.services.VehicleActivityService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vehicles")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class VehicleActivityController {
    private final VehicleActivityService service;

    @GetMapping("/{vehicleId}")
    public ResponseEntity<List<VehicleActivityResponseDTO>> getAllVehicleActivities(@Valid @PathVariable String vehicleId) {
        return ResponseEntity.ok().body(service.getVehicleHistory(vehicleId));
    }
}
