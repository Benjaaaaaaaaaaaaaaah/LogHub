package com.example.Actividad12.features.logs.dtos.response;

import com.example.Actividad12.features.logs.models.LogLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class LogResponseDto {

    private Long id;
    private String message;
    private LogLevel logLevel;
    private Long appId;
    private String appName;
    private LocalDateTime createdAt;
}