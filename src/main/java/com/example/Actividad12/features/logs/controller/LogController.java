package com.example.Actividad12.features.logs.controller;

import com.example.Actividad12.config.BaseResponse;
import com.example.Actividad12.config.OpenApiConfig;
import com.example.Actividad12.features.logs.dtos.request.LogCreateRequestDto;
import com.example.Actividad12.features.logs.dtos.response.LogResponseDto;
import com.example.Actividad12.features.logs.services.interfaces.domain.ILogCreateService;
import com.example.Actividad12.features.logs.services.interfaces.domain.ILogListService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@Tag(name = "Logs", description = "Gestión de logs de las aplicaciones registradas")
@RestController
@RequestMapping("/api/logs")
@AllArgsConstructor
public class LogController {

    private final ILogCreateService logCreateService;
    private final ILogListService logListService;

    @Operation(
        summary = "Registrar log",
        description = "Registra un nuevo log. Requiere header X-API-KEY válido.",
        parameters = {
            @Parameter(name = "X-API-KEY", in = ParameterIn.HEADER, required = true,
                description = "API Key de la aplicación que envía el log")
        }
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Log registrado correctamente"),
        @ApiResponse(responseCode = "400", description = "Error de validación"),
        @ApiResponse(responseCode = "401", description = "API Key ausente o inválida"),
        @ApiResponse(responseCode = "404", description = "Aplicación no encontrada")
    })
    @SecurityRequirement(name = OpenApiConfig.API_KEY_SCHEME)
    @PostMapping
    public ResponseEntity<BaseResponse<LogResponseDto>> create(
            @Valid @RequestBody LogCreateRequestDto request) {
        return ResponseEntity.ok(
                BaseResponse.ok(
                        logCreateService.execute(request),
                        "Log registrado correctamente"
                )
        );
    }

    @Operation(summary = "Listar logs", description = "Devuelve logs con filtros opcionales por appId y rango de fechas")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Logs obtenidos correctamente")
    })
    @GetMapping
    public ResponseEntity<BaseResponse<List<LogResponseDto>>> list(
            @Parameter(description = "ID de la aplicación") 
            @RequestParam(required = false) Long appId,
            
            @Parameter(description = "Fecha desde (formato: yyyy-MM-dd'T'HH:mm:ss)")
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime desde,
            
            @Parameter(description = "Fecha hasta (formato: yyyy-MM-dd'T'HH:mm:ss)")
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime hasta) {
        return ResponseEntity.ok(
                BaseResponse.ok(
                        logListService.execute(appId, desde, hasta),
                        "Logs listados correctamente"
                )
        );
    }
}