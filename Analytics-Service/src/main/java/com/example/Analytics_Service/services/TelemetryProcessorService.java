package com.example.Analytics_Service.services;

import com.example.Analytics_Service.domain.IncidentAlert;
import com.example.Analytics_Service.domain.VehicleActivity;
import com.example.Analytics_Service.dtos.TelemetryDTO;
import com.example.Analytics_Service.enums.Severity;
import com.example.Analytics_Service.enums.Status;
import com.example.Analytics_Service.repositories.IncidentAlertRepository;
import com.example.Analytics_Service.repositories.VehicleActivityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class TelemetryProcessorService {
    private final VehicleActivityRepository activityRepository;
    private final IncidentAlertRepository alertRepository;

    public void process(TelemetryDTO dto) {
        Status status;
        String alertDescription = null;

        if (dto.speed() > 100.0) {
            status = Status.OVERSPEEDING;
            alertDescription = "Speeding: " + dto.speed() + " km/h";
        } else if (dto.fuelLevel() < 15.0) { // Exemplo: reserva abaixo de 15%
            status = Status.LOW_FUEL;
            alertDescription = "Low fuel level: " + dto.fuelLevel() + "%";
        } else {
            status = Status.NORMAL;
        }

        VehicleActivity vehicle = VehicleActivity.builder()
                .vehicleId(dto.vehicleId())
                .speed(dto.speed())
                .fuelLevel(dto.fuelLevel())
                .latitude(dto.latitude())
                .longitude(dto.longitude())
                .timestamp(dto.timestamp())
                .status(status)
                .build();

        activityRepository.save(vehicle);

        // Salva o Alerta apenas se um problema foi detectado (se alertDescription não for null)
        if (alertDescription != null) {
            IncidentAlert alert = IncidentAlert.builder()
                    .vehicleId(dto.vehicleId())
                    .description(alertDescription)
                    .createdAt(Instant.now())
                    .severity(status == Status.OVERSPEEDING ? Severity.CRITICAL : Severity.WARNING)
                    .build();

            alertRepository.save(alert);
            System.out.println("Alert [" + status + "] generated for: " + dto.vehicleId());
        }
    }
}
