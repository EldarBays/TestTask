package com.example.TestTask.events.dto;

import java.time.Instant;
import java.util.UUID;

public record EventConfigResponse(
        UUID id,
        String eventType,
        String source,
        boolean enabled,
        Instant createdAt,
        Instant updatedAt
) {}
