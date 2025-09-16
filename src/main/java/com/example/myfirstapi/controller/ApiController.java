package com.example.myfirstapi.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
@Tag(name = "API Info", description = "Informações gerais da API")
public class ApiController {
    
    @GetMapping
    @Operation(summary = "Informações da API", description = "Retorna informações básicas sobre a API")
    @ApiResponse(responseCode = "200", description = "Informações retornadas com sucesso")
    public ResponseEntity<Map<String, Object>> getApiInfo() {
        Map<String, Object> info = new HashMap<>();
        info.put("name", "My First API");
        info.put("version", "1.0.0");
        info.put("description", "API Spring Boot com PostgreSQL e Swagger");
        info.put("endpoints", Map.of(
            "users", "/api/users",
            "health", "/api/health",
            "swagger", "/swagger-ui.html",
            "api-docs", "/api-docs"
        ));
        
        return ResponseEntity.ok(info);
    }
}
