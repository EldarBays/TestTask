package com.example.TestTask.events.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateEventConfigRequest(
        @NotBlank(message = "eventType cannot be blank")
        String eventType,

        @NotBlank(message = "source cannot be blank")
        String source,

        @NotNull(message = "enabled must not be null")
        boolean enabled
) {}
