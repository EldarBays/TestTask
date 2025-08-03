package com.example.TestTask.events.service.impl;

import com.example.TestTask.events.service.WebhookNotifierService;
import com.example.TestTask.events.model.Subscription;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Slf4j
@Service
public class WebhookNotifierServiceImpl implements WebhookNotifierService {

    private final WebClient webClient;

    public WebhookNotifierServiceImpl() {
        this.webClient = WebClient.create();
    }

    @Override
    public void notify(Subscription subscription, Object payload) {
        log.info("Отправка webhook на URL: {}", subscription.getCallbackUrl());

        webClient.post()
                .uri(subscription.getCallbackUrl())
                .bodyValue(payload)
                .retrieve()
                .toBodilessEntity()
                .doOnSuccess(response ->
                        log.info("Webhook для eventType '{}' успешно отправлен на {}. Статус: {}",
                                subscription.getEventType(), subscription.getCallbackUrl(), response.getStatusCode())
                )
                .doOnError(error ->
                        log.error("Ошибка при отправке webhook на {}: {}",
                                subscription.getCallbackUrl(), error.getMessage())
                )
                .subscribe();
    }
}
