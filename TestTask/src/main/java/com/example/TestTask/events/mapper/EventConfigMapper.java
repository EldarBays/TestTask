package com.example.TestTask.events.mapper;

import com.example.TestTask.events.dto.CreateEventConfigRequest;
import com.example.TestTask.events.dto.EventConfigResponse;
import com.example.TestTask.events.dto.UpdateEventConfigRequest;
import com.example.TestTask.events.model.EventConfig;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EventConfigMapper {

    EventConfigResponse toResponse(EventConfig eventConfig);

    EventConfig toEntity(CreateEventConfigRequest request);

    void updateFromDto(UpdateEventConfigRequest request, @MappingTarget EventConfig eventConfig);
}
