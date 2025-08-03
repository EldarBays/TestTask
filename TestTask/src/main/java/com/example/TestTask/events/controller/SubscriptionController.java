package com.example.TestTask.events.controller;

import com.example.TestTask.events.dto.CreateSubscriptionRequest;
import com.example.TestTask.events.dto.SubscriptionResponse;
import com.example.TestTask.events.service.SubscriptionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/subscription")
@RequiredArgsConstructor
@Tag(name = "Subscriptions", description = "API для управления подписками на события")
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    @Operation(summary = "Создать новую подписку", description = "Создает webhook-подписку на определенный тип события.")
    @ApiResponse(responseCode = "201", description = "Подписка успешно создана")
    @PostMapping
    public ResponseEntity<SubscriptionResponse> createSubscription(@Valid @RequestBody CreateSubscriptionRequest request) {
        SubscriptionResponse response = subscriptionService.create(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}