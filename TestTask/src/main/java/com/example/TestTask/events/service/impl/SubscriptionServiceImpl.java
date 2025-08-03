package com.example.TestTask.events.service.impl;

import com.example.TestTask.events.dto.CreateSubscriptionRequest;
import com.example.TestTask.events.dto.SubscriptionResponse;
import com.example.TestTask.events.mapper.SubscriptionMapper;
import com.example.TestTask.events.model.Subscription;
import com.example.TestTask.events.repository.SubscriptionRepository;
import com.example.TestTask.events.service.SubscriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class SubscriptionServiceImpl implements SubscriptionService {

    private final SubscriptionRepository subscriptionRepository;
    private final SubscriptionMapper subscriptionMapper;

    @Override
    @Transactional
    public SubscriptionResponse create(CreateSubscriptionRequest request) {
        Subscription subscription = subscriptionMapper.toEntity(request);

        Subscription savedSubscription = subscriptionRepository.save(subscription);

        return subscriptionMapper.toResponse(savedSubscription);
    }
}