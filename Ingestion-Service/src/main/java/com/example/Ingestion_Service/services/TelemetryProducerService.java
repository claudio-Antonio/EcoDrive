package com.example.Ingestion_Service.services;

import com.example.Ingestion_Service.dto.TelemetryDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TelemetryProducerService {
    private final KafkaTemplate<String, TelemetryDTO> kafkaTemplate;

    public void processAndSend(TelemetryDTO telemetryDTO) {
        if(telemetryDTO.speed() < 0) {
            System.out.println("Vehicle " + telemetryDTO.vehicleId() + " have speed negative");
            return;
        }

        kafkaTemplate.send("ingestion-topic",  telemetryDTO);
    }
}
