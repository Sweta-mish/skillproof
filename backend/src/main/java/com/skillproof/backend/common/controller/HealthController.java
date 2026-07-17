package com.skillproof.backend.common.controller;

import com.skillproof.backend.common.dto.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HealthController {

    @GetMapping("/health")
    public ApiResponse<Map<String, String>> health() {
        Map<String, String> data = Map.of(
                "status", "UP",
                "database", "Connected"
        );
        return ApiResponse.success(data);
    }
}