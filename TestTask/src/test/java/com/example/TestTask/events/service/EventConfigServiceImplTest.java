package com.example.TestTask.events.service;

import com.example.TestTask.events.dto.UpdateEventConfigRequest;
import com.example.TestTask.events.event.EventConfigChangedEvent;
import com.example.TestTask.events.exception.ResourceNotFoundException;
import com.example.TestTask.events.mapper.EventConfigMapper;
import com.example.TestTask.events.model.EventConfig;
import com.example.TestTask.events.repository.EventConfigRepository;
import com.example.TestTask.events.service.impl.EventConfigServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EventConfigServiceImplTest {

    @Mock
    private EventConfigRepository eventConfigRepository;

    @Mock
    private EventConfigMapper eventConfigMapper;

    @Mock
    private ApplicationEventPublisher eventPublisher;

    @InjectMocks
    private EventConfigServiceImpl eventConfigService;

    @Test
    void update_shouldUpdateConfigAndPublishEvent_whenConfigExists() {
        UUID configId = UUID.randomUUID();
        var request = new UpdateEventConfigRequest("UPDATED_TYPE", "source1", false);
        var existingConfig = new EventConfig(); // Представляем существующую конфигурацию
        existingConfig.setId(configId);

        when(eventConfigRepository.findById(configId)).thenReturn(Optional.of(existingConfig));
        when(eventConfigRepository.save(any(EventConfig.class))).thenReturn(existingConfig);

        eventConfigService.update(configId, request);

        verify(eventConfigMapper).updateFromDto(request, existingConfig);
        verify(eventConfigRepository).save(existingConfig);
        verify(eventPublisher).publishEvent(any(EventConfigChangedEvent.class));
    }

    @Test
    void update_shouldThrowResourceNotFoundException_whenConfigDoesNotExist() {
        UUID nonExistentId = UUID.randomUUID();
        var request = new UpdateEventConfigRequest("TYPE", "source", true);
        when(eventConfigRepository.findById(nonExistentId)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> eventConfigService.update(nonExistentId, request));
    }
}