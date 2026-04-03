package com.example.Analytics_Service.dtos;

import jakarta.validation.Valid;

import java.time.Instant;

public record TelemetryDTO(@Valid String vehicleId, @Valid Double speed, @Valid Double fuelLevel, Double latitude, @Valid Double longitude, @Valid Instant timestamp) {
}
