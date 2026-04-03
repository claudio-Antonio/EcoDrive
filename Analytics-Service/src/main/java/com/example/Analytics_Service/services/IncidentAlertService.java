package com.example.Analytics_Service.services;

import com.example.Analytics_Service.dtos.IncidentAlertResponseDTO;
import com.example.Analytics_Service.repositories.IncidentAlertRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class IncidentAlertService {
    private final IncidentAlertRepository repository;

    public List<IncidentAlertResponseDTO> findAllAlerts() {
        return repository.findAll()
                .stream()
                .map(IncidentAlertResponseDTO::new)
                .toList();
    }

    public IncidentAlertResponseDTO findById(Long id) {
        IncidentAlertResponseDTO response = new IncidentAlertResponseDTO(repository.findById(id).orElseThrow(() -> new RuntimeException("not found")));
        return response;
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
