package com.example.TestTask.events.service;

import com.example.TestTask.events.dto.CreateSubscriptionRequest;
import com.example.TestTask.events.dto.SubscriptionResponse;

public interface SubscriptionService {

    SubscriptionResponse create(CreateSubscriptionRequest request);
}