package com.example.Actividad12.features.application.services.impl.domain;

import com.example.Actividad12.features.application.dtos.response.ApplicationResponseDto;
import com.example.Actividad12.features.application.mappers.ApplicationMapper;
import com.example.Actividad12.features.application.repositories.IApplicationRepository;
import com.example.Actividad12.features.application.services.interfaces.domain.IApplicationListService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ApplicationListService implements IApplicationListService {

    private final IApplicationRepository applicationRepository;
    private final ApplicationMapper applicationMapper;

    @Override
    public List<ApplicationResponseDto> execute() {
        return applicationRepository.findAll()
                .stream()
                .map(applicationMapper::toDto)
                .toList();
    }
}