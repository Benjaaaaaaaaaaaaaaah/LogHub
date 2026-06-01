package com.example.Actividad12.features.application.services.impl.domain;

import com.example.Actividad12.features.application.dtos.request.ApplicationCreateRequestDto;
import com.example.Actividad12.features.application.dtos.response.ApplicationResponseDto;
import com.example.Actividad12.features.application.mappers.ApplicationMapper;
import com.example.Actividad12.features.application.models.Application;
import com.example.Actividad12.features.application.repositories.IApplicationRepository;
import com.example.Actividad12.features.application.services.interfaces.domain.IApplicationCreateService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ApplicationCreateService implements IApplicationCreateService {

    private final IApplicationRepository applicationRepository;
    private final ApplicationMapper applicationMapper;

    @Override
    public ApplicationResponseDto execute(ApplicationCreateRequestDto request) {
        Application application = applicationMapper.toEntity(request);
        Application saved = applicationRepository.save(application);
        return applicationMapper.toDto(saved);
    }
}