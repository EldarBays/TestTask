package com.example.TestTask.events.service;

import com.example.TestTask.events.dto.CreateEventConfigRequest;
import com.example.TestTask.events.dto.EventConfigResponse;
import com.example.TestTask.events.dto.UpdateEventConfigRequest;

import java.util.List;
import java.util.Map;
import java.util.UUID;

public interface EventConfigService {

    EventConfigResponse create(CreateEventConfigRequest request);

    EventConfigResponse update(UUID id, UpdateEventConfigRequest request);

    List<EventConfigResponse> findAll(String eventType, String source);

    Map<String, List<EventConfigResponse>> findGroupedBySource();
}
