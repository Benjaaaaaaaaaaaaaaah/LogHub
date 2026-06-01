package com.example.Actividad12.features.application.services.interfaces.domain;

import com.example.Actividad12.features.application.dtos.request.ApplicationCreateRequestDto;
import com.example.Actividad12.features.application.dtos.response.ApplicationResponseDto;

public interface IApplicationCreateService {
    ApplicationResponseDto execute(ApplicationCreateRequestDto request);
}
