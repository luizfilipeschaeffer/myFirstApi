package com.example.myfirstapi.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/health")
@Tag(name = "Health Check", description = "Endpoints para verificação de saúde da API")
public class HealthController {
    
    @GetMapping
    @Operation(summary = "Verificar status da API", description = "Retorna informações sobre o status da API")
    @ApiResponse(responseCode = "200", description = "API funcionando normalmente")
    public ResponseEntity<Map<String, Object>> healthCheck() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "UP");
        response.put("timestamp", LocalDateTime.now());
        response.put("service", "My First API");
        response.put("version", "1.0.0");
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/info")
    @Operation(summary = "Informações da API", description = "Retorna informações detalhadas sobre a API")
    @ApiResponse(responseCode = "200", description = "Informações retornadas com sucesso")
    public ResponseEntity<Map<String, Object>> getInfo() {
        Map<String, Object> info = new HashMap<>();
        info.put("name", "My First API");
        info.put("description", "API Spring Boot com PostgreSQL e Swagger");
        info.put("version", "1.0.0");
        info.put("javaVersion", System.getProperty("java.version"));
        info.put("springBootVersion", "3.2.0");
        info.put("database", "PostgreSQL");
        info.put("documentation", "/swagger-ui.html");
        
        return ResponseEntity.ok(info);
    }
}
