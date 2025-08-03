package com.example.TestTask.events.controller;

import com.example.TestTask.events.dto.CreateEventConfigRequest;
import com.example.TestTask.events.dto.EventConfigResponse;
import com.example.TestTask.events.dto.UpdateEventConfigRequest;
import com.example.TestTask.events.service.EventConfigService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/event-config")
@RequiredArgsConstructor
@Tag(name = "Event Configs", description = "API для управления конфигурациями событий")
public class EventConfigController {

    private final EventConfigService eventConfigService;

    @Operation(summary = "Создать новую конфигурацию события", description = "Создает новую конфигурацию. Все поля обязательны.")
    @ApiResponse(responseCode = "201", description = "Конфигурация успешно создана")
    @PostMapping
    public ResponseEntity<EventConfigResponse> createEventConfig(@Valid @RequestBody CreateEventConfigRequest request) {
        EventConfigResponse response = eventConfigService.create(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @Operation(summary = "Обновить существующую конфигурацию", description = "Находит конфигурацию по ID и обновляет ее данные.")
    @ApiResponse(responseCode = "200", description = "Конфигурация успешно обновлена")
    @ApiResponse(responseCode = "404", description = "Конфигурация с указанным ID не найдена")
    @PutMapping("/{id}")
    public ResponseEntity<EventConfigResponse> updateEventConfig(@Parameter(description = "Уникальный идентификатор конфигурации") @PathVariable UUID id, @Valid @RequestBody UpdateEventConfigRequest request) {
        EventConfigResponse response = eventConfigService.update(id, request);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Получить список конфигураций", description = "Возвращает список всех конфигураций с возможностью фильтрации по eventType и source.")
    @GetMapping
    public ResponseEntity<List<EventConfigResponse>> getAllEventConfigs(
            @Parameter(description = "Фильтр по типу события") @RequestParam(required = false) String eventType,
            @Parameter(description = "Фильтр по источнику") @RequestParam(required = false) String source) {
        List<EventConfigResponse> responses = eventConfigService.findAll(eventType, source);
        return ResponseEntity.ok(responses);
    }
}