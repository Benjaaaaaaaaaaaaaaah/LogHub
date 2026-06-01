package com.example.Actividad12.features.logs.mappers;

import com.example.Actividad12.features.logs.dtos.response.LogResponseDto;
import com.example.Actividad12.features.logs.models.Log;
import org.springframework.stereotype.Component;

@Component
public class LogMapper {

    public LogResponseDto toDto(Log entity) {
        return LogResponseDto.builder()
                .id(entity.getId())
                .message(entity.getMessage())
                .logLevel(entity.getLogLevel())
                .appId(entity.getApplication().getId())
                .appName(entity.getApplication().getName())
                .createdAt(entity.getCreatedAt())
                .build();
    }
}