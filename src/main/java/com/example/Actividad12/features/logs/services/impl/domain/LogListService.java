package com.example.Actividad12.features.logs.services.impl.domain;

import com.example.Actividad12.features.logs.dtos.response.LogResponseDto;
import com.example.Actividad12.features.logs.mappers.LogMapper;
import com.example.Actividad12.features.logs.repositories.ILogRepository;
import com.example.Actividad12.features.logs.services.interfaces.domain.ILogListService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class LogListService implements ILogListService {

    private final ILogRepository logRepository;
    private final LogMapper logMapper;

    @Override
    public List<LogResponseDto> execute(Long appId, LocalDateTime desde, LocalDateTime hasta) {

        if (appId != null && desde != null && hasta != null) {
            return logRepository.findByApplication_IdAndCreatedAtBetween(appId, desde, hasta)
                    .stream().map(logMapper::toDto).toList();
        }

        if (appId != null) {
            return logRepository.findByApplication_Id(appId)
                    .stream().map(logMapper::toDto).toList();
        }

        if (desde != null && hasta != null) {
            return logRepository.findByCreatedAtBetween(desde, hasta)
                    .stream().map(logMapper::toDto).toList();
        }

        return logRepository.findAll()
                .stream().map(logMapper::toDto).toList();
    }
}