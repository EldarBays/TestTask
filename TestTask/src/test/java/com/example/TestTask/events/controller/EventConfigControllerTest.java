package com.example.TestTask.events.controller;

import com.example.TestTask.events.dto.CreateEventConfigRequest;
import com.example.TestTask.events.dto.UpdateEventConfigRequest;
import com.example.TestTask.events.model.EventConfig;
import com.example.TestTask.events.model.Subscription;
import com.example.TestTask.events.repository.EventConfigRepository;
import com.example.TestTask.events.repository.SubscriptionRepository;
import com.example.TestTask.events.service.WebhookNotifierService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.timeout;
import static org.mockito.Mockito.verify;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class EventConfigControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private EventConfigRepository eventConfigRepository;

    @Autowired
    private SubscriptionRepository subscriptionRepository;

    @Autowired
    private WebhookNotifierService webhookNotifier;

    @TestConfiguration
    static class TestConfig {
        @Bean
        @Primary
        public WebhookNotifierService webhookNotifierService() {
            return Mockito.mock(WebhookNotifierService.class);
        }
    }

    @Test
    void updateEventConfig_shouldTriggerAsyncNotification() throws Exception {

        Subscription subscription = new Subscription();
        subscription.setEventType("USER_UPDATED");
        subscription.setActive(true);
        subscription.setCallbackUrl("http://test-webhook.url/notify");
        subscriptionRepository.save(subscription);

        EventConfig config = new EventConfig();
        config.setEventType("USER_UPDATED");
        config.setSource("test-source");
        config.setEnabled(true);
        EventConfig savedConfig = eventConfigRepository.save(config);

        var updateRequest = new UpdateEventConfigRequest("USER_UPDATED", "new-source", false);

        mockMvc.perform(put("/api/v1/event-config/" + savedConfig.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateRequest)))
                .andExpect(status().isOk());

        verify(webhookNotifier, timeout(2000).times(1)).notify(any(Subscription.class), any());
    }

    @Test
    void createEventConfig_withInvalidData_shouldReturnBadRequest() throws Exception {
        var request = new CreateEventConfigRequest("", "postman", true);

        mockMvc.perform(post("/api/v1/event-config")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Validation Failed"))
                .andExpect(jsonPath("$.messages[0].eventType").value("eventType cannot be blank"));
    }

    @Test
    void createEventConfig_shouldReturnCreatedConfig() throws Exception {
        var request = new CreateEventConfigRequest("API_TEST", "postman", true);

        mockMvc.perform(post("/api/v1/event-config")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.eventType").value("API_TEST"))
                .andExpect(jsonPath("$.source").value("postman"))
                .andExpect(jsonPath("$.enabled").value(true));
    }
}
