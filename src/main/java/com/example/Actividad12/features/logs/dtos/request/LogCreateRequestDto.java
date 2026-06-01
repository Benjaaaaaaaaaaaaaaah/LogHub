package com.example.Actividad12.features.logs.dtos.request;

import com.example.Actividad12.features.logs.models.LogLevel;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LogCreateRequestDto {

    @NotBlank(message = "El mensaje es obligatorio")
    private String message;

    @NotNull(message = "El nivel de log es obligatorio")
    private LogLevel logLevel;

    @NotNull(message = "El ID de la aplicación es obligatorio")
    private Long appId;
}