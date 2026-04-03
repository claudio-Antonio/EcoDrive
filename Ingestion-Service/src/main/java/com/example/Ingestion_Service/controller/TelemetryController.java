package com.example.Ingestion_Service.controller;

import com.example.Ingestion_Service.dto.TelemetryDTO;
import com.example.Ingestion_Service.services.TelemetryProducerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/telemetry")
@RequiredArgsConstructor
public class TelemetryController {
    private final TelemetryProducerService service;

    @PostMapping
    public ResponseEntity<Void> receive(@Valid @RequestBody TelemetryDTO data) {
        service.processAndSend(data);
        return ResponseEntity.accepted().build();
    }
}
