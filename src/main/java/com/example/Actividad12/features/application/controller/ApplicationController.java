package com.example.Actividad12.features.application.controller;

import com.example.Actividad12.config.BaseResponse;
import com.example.Actividad12.config.OpenApiConfig;
import com.example.Actividad12.features.application.dtos.request.ApplicationCreateRequestDto;
import com.example.Actividad12.features.application.dtos.response.ApplicationResponseDto;
import com.example.Actividad12.features.application.services.interfaces.domain.IApplicationCreateService;
import com.example.Actividad12.features.application.services.interfaces.domain.IApplicationListService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Applications", description = "Gestión de aplicaciones clientes de LogHub")
@RestController
@RequestMapping("/api/applications")
@AllArgsConstructor
public class ApplicationController {

    private final IApplicationCreateService applicationCreateService;
    private final IApplicationListService applicationListService;

    @Operation(summary = "Registrar aplicación", description = "Registra una nueva aplicación y genera su API Key automáticamente")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Aplicación registrada correctamente"),
        @ApiResponse(responseCode = "400", description = "Error de validación")
    })
    @PostMapping
    public ResponseEntity<BaseResponse<ApplicationResponseDto>> create(
            @Valid @RequestBody ApplicationCreateRequestDto request) {
        return ResponseEntity.ok(
                BaseResponse.ok(
                        applicationCreateService.execute(request),
                        "Aplicación registrada correctamente"
                )
        );
    }

    @Operation(summary = "Listar aplicaciones", description = "Devuelve todas las aplicaciones registradas")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Listado obtenido correctamente")
    })
    @GetMapping
    public ResponseEntity<BaseResponse<List<ApplicationResponseDto>>> list() {
        return ResponseEntity.ok(
                BaseResponse.ok(
                        applicationListService.execute(),
                        "Aplicaciones listadas correctamente"
                )
        );
    }
}