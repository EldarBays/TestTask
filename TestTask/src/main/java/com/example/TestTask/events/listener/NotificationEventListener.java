package com.example.TestTask.events.listener;

import com.example.TestTask.events.event.EventConfigChangedEvent;
import com.example.TestTask.events.model.Subscription;
import com.example.TestTask.events.repository.SubscriptionRepository;
import com.example.TestTask.events.service.WebhookNotifierService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class NotificationEventListener {

    private final SubscriptionRepository subscriptionRepository;
    private final WebhookNotifierService webhookNotifierService;

    @Async
    @EventListener
    public void handleEventConfigChange(EventConfigChangedEvent event) {
        log.info("Получено событие об изменении конфигурации: {}", event);

        List<Subscription> subscriptions = subscriptionRepository.findAllByEventTypeAndActiveTrue(event.eventType());

        if (subscriptions.isEmpty()) {
            log.info("Для события '{}' не найдено активных подписок. Уведомления не отправляются.", event.eventType());
            return;
        }

        log.info("Найдено {} подписок для события '{}'. Начинаем рассылку.", subscriptions.size(), event.eventType());

        Map<String, Object> payload = Map.of(
                "message", "Configuration for event type '" + event.eventType() + "' has been updated.",
                "configId", event.eventConfigId()
        );

        subscriptions.forEach(subscription -> webhookNotifierService.notify(subscription, payload));
    }
}