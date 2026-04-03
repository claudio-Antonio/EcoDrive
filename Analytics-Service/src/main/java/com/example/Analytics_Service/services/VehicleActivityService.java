package com.example.Analytics_Service.services;

import com.example.Analytics_Service.domain.VehicleActivity;
import com.example.Analytics_Service.dtos.VehicleActivityResponseDTO;
import com.example.Analytics_Service.repositories.VehicleActivityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VehicleActivityService {
    private final VehicleActivityRepository repository;

    public List<VehicleActivityResponseDTO> getVehicleHistory(String vehicleId) {
        List<VehicleActivityResponseDTO> response = repository
                .findByVehicleIdOrderByTimestampDesc(vehicleId)
                .stream()
                .map(p -> new VehicleActivityResponseDTO(p))
                .toList();
        return response;
    }

}
