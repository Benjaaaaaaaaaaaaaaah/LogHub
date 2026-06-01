package com.example.Actividad12.features.logs.services.interfaces.domain;

import com.example.Actividad12.features.logs.dtos.request.LogCreateRequestDto;
import com.example.Actividad12.features.logs.dtos.response.LogResponseDto;

public interface ILogCreateService {
    LogResponseDto execute(LogCreateRequestDto request);
}
