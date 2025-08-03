package com.example.TestTask.events.dto;

import java.util.UUID;

public record SubscriptionResponse(
        UUID id,
        String eventType,
        String callbackUrl,
        boolean active
) {}
