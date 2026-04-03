package com.example.Analytics_Service.domain;

import com.example.Analytics_Service.enums.Status;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Table(name = "tb_vehicle_activity")
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class VehicleActivity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @Column(nullable = false)
    String vehicleId;
    @Column(nullable = false)
    Double speed;
    @Column(nullable = false)
    Double fuelLevel;
    @Column(nullable = false)
    Double latitude;
    @Column(nullable = false)
    Double longitude;
    @Column(nullable = false)
    Instant timestamp;
    @Column(nullable = false)
    Status status;
}
