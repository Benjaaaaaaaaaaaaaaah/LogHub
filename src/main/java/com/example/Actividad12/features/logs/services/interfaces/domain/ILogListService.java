package com.example.Actividad12.features.logs.services.interfaces.domain;

import com.example.Actividad12.features.logs.dtos.response.LogResponseDto;
import java.time.LocalDateTime;
import java.util.List;

public interface ILogListService {
    List<LogResponseDto> execute(Long appId, LocalDateTime desde, LocalDateTime hasta);
}