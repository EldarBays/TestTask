package com.example.TestTask.events.controller;

import com.example.TestTask.events.dto.EventConfigResponse;
import com.example.TestTask.events.event.EventConfigChangedEvent;
import com.example.TestTask.events.service.EventConfigService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
@Tag(name = "UI & Test Endpoints", description = "Вспомогательные эндпоинты")
public class ApiController {

    private final EventConfigService eventConfigService;
    private final ApplicationEventPublisher eventPublisher;

    @Operation(summary = "Получить сгруппированные конфигурации", description = "Возвращает конфигурации, сгруппированные по полю 'source'. Удобно для UI.")
    @GetMapping("/ui/event-configs")
    public ResponseEntity<Map<String, List<EventConfigResponse>>> getGroupedEventConfigs() {
        Map<String, List<EventConfigResponse>> groupedConfigs = eventConfigService.findGroupedBySource();
        return ResponseEntity.ok(groupedConfigs);
    }

    @Operation(summary = "Триггер для тестового уведомления", description = "Инициирует тестовое событие для проверки работы механизма webhook-уведомлений.")
    @PostMapping("/notify/test")
    public ResponseEntity<Void> triggerTestNotification() {
        var testEvent = new EventConfigChangedEvent(UUID.randomUUID(), "TEST_EVENT");
        eventPublisher.publishEvent(testEvent);
        return ResponseEntity.accepted().build();
    }
}
