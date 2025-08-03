package com.example.TestTask.events.dto;

import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.URL;

public record CreateSubscriptionRequest(
        @NotBlank(message = "eventType cannot be blank")
        String eventType,

        @NotBlank(message = "callbackUrl cannot be blank")
        @URL(message = "callbackUrl must be a valid URL")
        String callbackUrl
) {}
