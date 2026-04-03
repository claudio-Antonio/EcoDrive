package com.example.Analytics_Service.dtos;

import com.example.Analytics_Service.domain.IncidentAlert;
import com.example.Analytics_Service.enums.Severity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;

public record IncidentAlertResponseDTO(@NotNull Long id, @NotBlank String vehicleId, @NotBlank String description, @NotNull Severity severity, @NotNull Instant createdAt) {
    public IncidentAlertResponseDTO(IncidentAlert alert) {
        this(alert.getId(), alert.getVehicleId(), alert.getDescription(), alert.getSeverity(), alert.getCreatedAt());
    }
}