package com.example.TestTask.events.mapper;

import com.example.TestTask.events.dto.CreateSubscriptionRequest;
import com.example.TestTask.events.dto.SubscriptionResponse;
import com.example.TestTask.events.model.Subscription;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SubscriptionMapper {

    SubscriptionResponse toResponse(Subscription subscription);

    @Mapping(target = "active", constant = "true")
    Subscription toEntity(CreateSubscriptionRequest request);
}
