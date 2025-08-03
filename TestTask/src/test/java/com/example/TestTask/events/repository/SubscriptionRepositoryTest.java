package com.example.TestTask.events.repository;

import com.example.TestTask.events.model.Subscription;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class SubscriptionRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private SubscriptionRepository subscriptionRepository;

    @Test
    void findAllByEventTypeAndActiveTrue_shouldReturnOnlyActiveSubscriptionsForEventType() {
        String targetEventType = "USER_LOGIN";

        Subscription activeSub = new Subscription();
        activeSub.setEventType(targetEventType);
        activeSub.setActive(true);
        activeSub.setCallbackUrl("http://correct.url");
        entityManager.persist(activeSub);

        Subscription inactiveSub = new Subscription();
        inactiveSub.setEventType(targetEventType);
        inactiveSub.setActive(false);
        inactiveSub.setCallbackUrl("http://inactive.url");
        entityManager.persist(inactiveSub);

        Subscription otherTypeSub = new Subscription();
        otherTypeSub.setEventType("ORDER_CREATED");
        otherTypeSub.setActive(true);
        otherTypeSub.setCallbackUrl("http://other.url");
        entityManager.persist(otherTypeSub);

        entityManager.flush();

        List<Subscription> found = subscriptionRepository.findAllByEventTypeAndActiveTrue(targetEventType);

        assertThat(found).hasSize(1);
        assertThat(found.get(0).getCallbackUrl()).isEqualTo("http://correct.url");
    }
}