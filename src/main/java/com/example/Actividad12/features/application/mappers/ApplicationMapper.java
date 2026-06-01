package com.example.Actividad12.features.application.mappers;

import com.example.Actividad12.features.application.dtos.request.ApplicationCreateRequestDto;
import com.example.Actividad12.features.application.dtos.response.ApplicationResponseDto;
import com.example.Actividad12.features.application.models.Application;
import org.springframework.stereotype.Component;

@Component
public class ApplicationMapper {

    public Application toEntity(ApplicationCreateRequestDto dto) {
        return Application.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .email(dto.getEmail())
                .build();
    }

    public ApplicationResponseDto toDto(Application entity) {
        return ApplicationResponseDto.builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .email(entity.getEmail())
                .apiKey(entity.getApiKey())
                .build();
    }
}