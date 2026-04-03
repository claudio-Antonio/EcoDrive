package com.example.Analytics_Service.controllers;

import com.example.Analytics_Service.dtos.IncidentAlertResponseDTO;
import com.example.Analytics_Service.services.IncidentAlertService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alerts")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class IncidentAlertController {
    private final IncidentAlertService service;

    @GetMapping
    public ResponseEntity<List<IncidentAlertResponseDTO>> getAllAlerts() {
        return  ResponseEntity.ok().body(service.findAllAlerts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<IncidentAlertResponseDTO> getAlert(@PathVariable Long id) {
        return  ResponseEntity.ok().body(service.findById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletebyId(@Valid @PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
