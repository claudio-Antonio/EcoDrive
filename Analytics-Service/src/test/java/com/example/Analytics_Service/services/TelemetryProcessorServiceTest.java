package com.example.Analytics_Service.services;

import static org.junit.jupiter.api.Assertions.*;
import com.example.Analytics_Service.domain.IncidentAlert;
import com.example.Analytics_Service.domain.VehicleActivity;
import com.example.Analytics_Service.dtos.TelemetryDTO;
import com.example.Analytics_Service.enums.Severity;
import com.example.Analytics_Service.enums.Status;
import com.example.Analytics_Service.repositories.IncidentAlertRepository;
import com.example.Analytics_Service.repositories.VehicleActivityRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TelemetryProcessorServiceTest {

    @Mock
    private VehicleActivityRepository activityRepository;

    @Mock
    private IncidentAlertRepository alertRepository;

    @InjectMocks
    private TelemetryProcessorService service;

    private TelemetryDTO normalDTO;

    @BeforeEach
    void setUp() {
        normalDTO = new TelemetryDTO("VH-001", 60.0, 50.0, -23.55, -46.63, Instant.now());
    }

    // -------------------------
    // VehicleActivity
    // -------------------------

    @Test
    @DisplayName("Deve salvar VehicleActivity com status NORMAL quando condições são normais")
    void shouldSaveActivityWithNormalStatus() {
        service.process(normalDTO);

        ArgumentCaptor<VehicleActivity> captor = ArgumentCaptor.forClass(VehicleActivity.class);
        verify(activityRepository).save(captor.capture());

        VehicleActivity saved = captor.getValue();
        assertThat(saved.getVehicleId()).isEqualTo("VH-001");
        assertThat(saved.getSpeed()).isEqualTo(60.0);
        assertThat(saved.getFuelLevel()).isEqualTo(50.0);
        assertThat(saved.getStatus()).isEqualTo(Status.NORMAL);
    }

    @Test
    @DisplayName("Deve salvar VehicleActivity com status OVERSPEEDING quando velocidade > 100")
    void shouldSaveActivityWithOverspeedingStatus() {
        TelemetryDTO fastDTO = new TelemetryDTO("VH-002", 150.0, 50.0, -23.55, -46.63, Instant.now());

        service.process(fastDTO);

        ArgumentCaptor<VehicleActivity> captor = ArgumentCaptor.forClass(VehicleActivity.class);
        verify(activityRepository).save(captor.capture());

        assertThat(captor.getValue().getStatus()).isEqualTo(Status.OVERSPEEDING);
    }

    @Test
    @DisplayName("Deve salvar VehicleActivity com status LOW_FUEL quando combustível < 15%")
    void shouldSaveActivityWithLowFuelStatus() {
        TelemetryDTO lowFuelDTO = new TelemetryDTO("VH-003", 60.0, 10.0, -23.55, -46.63, Instant.now());

        service.process(lowFuelDTO);

        ArgumentCaptor<VehicleActivity> captor = ArgumentCaptor.forClass(VehicleActivity.class);
        verify(activityRepository).save(captor.capture());

        assertThat(captor.getValue().getStatus()).isEqualTo(Status.LOW_FUEL);
    }

    // -------------------------
    // IncidentAlert — geração
    // -------------------------

    @Test
    @DisplayName("Não deve gerar alerta quando condições são normais")
    void shouldNotGenerateAlertWhenNormal() {
        service.process(normalDTO);

        verify(alertRepository, never()).save(any(IncidentAlert.class));
    }

    @Test
    @DisplayName("Deve gerar alerta CRITICAL quando velocidade > 100")
    void shouldGenerateCriticalAlertWhenOverspeeding() {
        TelemetryDTO fastDTO = new TelemetryDTO("VH-002", 150.0, 50.0, -23.55, -46.63, Instant.now());

        service.process(fastDTO);

        ArgumentCaptor<IncidentAlert> captor = ArgumentCaptor.forClass(IncidentAlert.class);
        verify(alertRepository).save(captor.capture());

        IncidentAlert alert = captor.getValue();
        assertThat(alert.getVehicleId()).isEqualTo("VH-002");
        assertThat(alert.getSeverity()).isEqualTo(Severity.CRITICAL);
        assertThat(alert.getDescription()).contains("150.0");
    }

    @Test
    @DisplayName("Deve gerar alerta WARNING quando combustível < 15%")
    void shouldGenerateWarningAlertWhenLowFuel() {
        TelemetryDTO lowFuelDTO = new TelemetryDTO("VH-003", 60.0, 10.0, -23.55, -46.63, Instant.now());

        service.process(lowFuelDTO);

        ArgumentCaptor<IncidentAlert> captor = ArgumentCaptor.forClass(IncidentAlert.class);
        verify(alertRepository).save(captor.capture());

        IncidentAlert alert = captor.getValue();
        assertThat(alert.getVehicleId()).isEqualTo("VH-003");
        assertThat(alert.getSeverity()).isEqualTo(Severity.WARNING);
        assertThat(alert.getDescription()).contains("10.0");
    }

    // -------------------------
    // Casos de fronteira
    // -------------------------

    @Test
    @DisplayName("Velocidade exatamente 100 não deve gerar alerta")
    void shouldNotAlertWhenSpeedIsExactly100() {
        TelemetryDTO borderDTO = new TelemetryDTO("VH-004", 100.0, 50.0, -23.55, -46.63, Instant.now());

        service.process(borderDTO);

        verify(alertRepository, never()).save(any());
    }

    @Test
    @DisplayName("Combustível exatamente 15% não deve gerar alerta")
    void shouldNotAlertWhenFuelIsExactly15() {
        TelemetryDTO borderDTO = new TelemetryDTO("VH-005", 60.0, 15.0, -23.55, -46.63, Instant.now());

        service.process(borderDTO);

        verify(alertRepository, never()).save(any());
    }

    @Test
    @DisplayName("OVERSPEEDING tem prioridade sobre LOW_FUEL")
    void overspeedingShouldTakePriorityOverLowFuel() {
        TelemetryDTO bothDTO = new TelemetryDTO("VH-006", 150.0, 10.0, -23.55, -46.63, Instant.now());

        service.process(bothDTO);

        ArgumentCaptor<IncidentAlert> captor = ArgumentCaptor.forClass(IncidentAlert.class);
        verify(alertRepository).save(captor.capture());

        assertThat(captor.getValue().getSeverity()).isEqualTo(Severity.CRITICAL);
    }
}