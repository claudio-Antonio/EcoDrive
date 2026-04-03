package com.example.Analytics_Service.infra.listeners;

import static org.junit.jupiter.api.Assertions.*;
import com.example.Analytics_Service.dtos.TelemetryDTO;
import com.example.Analytics_Service.services.TelemetryProcessorService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TelemetryListenerTest {

    @Mock
    private TelemetryProcessorService processorService;

    @InjectMocks
    private TelemetryListener listener;

    @Test
    @DisplayName("Deve delegar mensagem recebida ao TelemetryProcessorService")
    void shouldDelegateToProcessorService() {
        TelemetryDTO dto = new TelemetryDTO("VH-001", 80.0, 50.0, -23.55, -46.63, Instant.now());

        listener.listen(dto);

        verify(processorService, times(1)).process(dto);
    }

    @Test
    @DisplayName("Deve chamar process apenas uma vez por mensagem")
    void shouldCallProcessExactlyOnce() {
        TelemetryDTO dto = new TelemetryDTO("VH-002", 60.0, 30.0, -23.55, -46.63, Instant.now());

        listener.listen(dto);

        verify(processorService, times(1)).process(any(TelemetryDTO.class));
        verifyNoMoreInteractions(processorService);
    }
}