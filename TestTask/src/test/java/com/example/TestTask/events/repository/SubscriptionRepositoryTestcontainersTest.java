package com.example.TestTask.events.repository;

import com.example.TestTask.events.model.Subscription;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.support.TestPropertySourceUtils;
import org.springframework.transaction.annotation.Transactional;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.springframework.lang.NonNull;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@Testcontainers
@SpringBootTest
@Transactional
@ContextConfiguration(initializers = SubscriptionRepositoryTestcontainersTest.Initializer.class)
class SubscriptionRepositoryTestcontainersTest {

    @Container
    private static final PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:15-alpine");

    @Autowired
    private SubscriptionRepository subscriptionRepository;

    static class Initializer implements ApplicationContextInitializer<ConfigurableApplicationContext> {
        @Override
        public void initialize(@NonNull ConfigurableApplicationContext applicationContext) {
            TestPropertySourceUtils.addInlinedPropertiesToEnvironment(
                    applicationContext,
                    "spring.datasource.url=" + postgres.getJdbcUrl(),
                    "spring.datasource.username=" + postgres.getUsername(),
                    "spring.datasource.password=" + postgres.getPassword()
            );
        }
    }

    @Test
    void findAllByEventTypeAndActiveTrue_shouldWorkWithPostgreSQL() {
        String targetEventType = "USER_LOGIN_PG";

        Subscription activeSub = new Subscription();
        activeSub.setEventType(targetEventType);
        activeSub.setActive(true);
        activeSub.setCallbackUrl("http://correct.url");
        subscriptionRepository.save(activeSub);

        Subscription inactiveSub = new Subscription();
        inactiveSub.setEventType(targetEventType);
        inactiveSub.setActive(false);
        inactiveSub.setCallbackUrl("http://inactive.url");
        subscriptionRepository.save(inactiveSub);

        List<Subscription> found = subscriptionRepository.findAllByEventTypeAndActiveTrue(targetEventType);

        assertThat(found).hasSize(1);
        assertThat(found.get(0).getCallbackUrl()).isEqualTo("http://correct.url");
    }
}
