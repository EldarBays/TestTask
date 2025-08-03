package com.example.TestTask.events.service.impl;

import com.example.TestTask.events.dto.CreateEventConfigRequest;
import com.example.TestTask.events.dto.EventConfigResponse;
import com.example.TestTask.events.dto.UpdateEventConfigRequest;
import com.example.TestTask.events.event.EventConfigChangedEvent;
import com.example.TestTask.events.exception.ResourceNotFoundException;
import com.example.TestTask.events.mapper.EventConfigMapper;
import com.example.TestTask.events.model.EventConfig;
import com.example.TestTask.events.repository.EventConfigRepository;
import com.example.TestTask.events.service.EventConfigService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EventConfigServiceImpl implements EventConfigService {

    private final EventConfigRepository eventConfigRepository;
    private final EventConfigMapper eventConfigMapper;
    private final ApplicationEventPublisher eventPublisher;

    @Override
    @Transactional
    public EventConfigResponse create(CreateEventConfigRequest request) {
        EventConfig eventConfig = eventConfigMapper.toEntity(request);
        EventConfig savedConfig = eventConfigRepository.save(eventConfig);
        return eventConfigMapper.toResponse(savedConfig);
    }

    @Override
    @Transactional
    public EventConfigResponse update(UUID id, UpdateEventConfigRequest request) {
        EventConfig existingConfig = eventConfigRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("EventConfig with id " + id + " not found"));

        eventConfigMapper.updateFromDto(request, existingConfig);
        EventConfig updatedConfig = eventConfigRepository.save(existingConfig);

        eventPublisher.publishEvent(new EventConfigChangedEvent(updatedConfig.getId(), updatedConfig.getEventType()));

        return eventConfigMapper.toResponse(updatedConfig);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EventConfigResponse> findAll(String eventType, String source) {
        List<EventConfig> configs = eventConfigRepository.findAll();

        return configs.stream()
                .filter(config -> eventType == null || eventType.equals(config.getEventType()))
                .filter(config -> source == null || source.equals(config.getSource()))
                .map(eventConfigMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Map<String, List<EventConfigResponse>> findGroupedBySource() {
        return eventConfigRepository.findAll().stream()
                .map(eventConfigMapper::toResponse)
                .collect(Collectors.groupingBy(EventConfigResponse::source));
    }
}
