package com.example.Actividad12.features.application.dtos.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class ApplicationResponseDto {

    private Long id;
    private String name;
    private String description;
    private String email;
    private String apiKey;
}