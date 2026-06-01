package com.example.Actividad12.features.application.services.interfaces.domain;

import com.example.Actividad12.features.application.dtos.response.ApplicationResponseDto;
import java.util.List;

public interface IApplicationListService {
    List<ApplicationResponseDto> execute();
}
