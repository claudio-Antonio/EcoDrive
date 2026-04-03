package com.example.Analytics_Service.dtos;

import com.example.Analytics_Service.domain.VehicleActivity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;

public record VehicleActivityResponseDTO(@NotNull Long id, @NotBlank String vehicleId, @NotNull Double speed, @NotNull Double fuelLevel, @NotNull Double latitude, @NotNull Double longitude, @NotNull Instant timestamp) {
    public VehicleActivityResponseDTO(VehicleActivity activity) {
        this(activity.getId(), activity.getVehicleId(), activity.getSpeed(), activity.getFuelLevel(), activity.getLatitude(), activity.getLongitude(), activity.getTimestamp());
    }
}
