package com.example.Actividad12.features.logs.services.impl.domain;

import com.example.Actividad12.config.exceptions.ApplicationNotFoundException;
import com.example.Actividad12.features.application.models.Application;
import com.example.Actividad12.features.application.repositories.IApplicationRepository;
import com.example.Actividad12.features.logs.dtos.request.LogCreateRequestDto;
import com.example.Actividad12.features.logs.dtos.response.LogResponseDto;
import com.example.Actividad12.features.logs.mappers.LogMapper;
import com.example.Actividad12.features.logs.models.Log;
import com.example.Actividad12.features.logs.repositories.ILogRepository;
import com.example.Actividad12.features.logs.services.interfaces.domain.ILogCreateService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class LogCreateService implements ILogCreateService {

    private final ILogRepository logRepository;
    private final IApplicationRepository applicationRepository;
    private final LogMapper logMapper;

    @Override
    public LogResponseDto execute(LogCreateRequestDto request) {
        Application application = applicationRepository.findById(request.getAppId())
                .orElseThrow(() -> new ApplicationNotFoundException(
                    "No existe una aplicación con id: " + request.getAppId()
                ));

        Log log = Log.builder()
                .message(request.getMessage())
                .logLevel(request.getLogLevel())
                .application(application)
                .build();

        Log saved = logRepository.save(log);
        return logMapper.toDto(saved);
    }
}