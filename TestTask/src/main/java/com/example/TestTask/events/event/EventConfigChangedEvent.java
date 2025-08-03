package com.example.TestTask.events.event;

import java.util.UUID;

public record EventConfigChangedEvent(UUID eventConfigId, String eventType) {
}