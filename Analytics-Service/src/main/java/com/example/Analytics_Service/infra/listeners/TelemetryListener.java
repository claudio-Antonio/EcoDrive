package com.example.Analytics_Service.infra.listeners;

import com.example.Analytics_Service.dtos.TelemetryDTO;
import com.example.Analytics_Service.services.TelemetryProcessorService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TelemetryListener {
    private final TelemetryProcessorService processorService;

    @KafkaListener(
            topics = "ingestion-topic",
            groupId = "analytics-group"
    )
    public void listen(TelemetryDTO telemetryDTO) {
        processorService.process(telemetryDTO);
    }
}
