package com.example.TestTask.events.service;

import com.example.TestTask.events.model.Subscription;

public interface WebhookNotifierService {

    void notify(Subscription subscription, Object payload);
}
