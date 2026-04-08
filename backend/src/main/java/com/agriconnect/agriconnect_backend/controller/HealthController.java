package com.agriconnect.agriconnect_backend.controller;

import com.agriconnect.agriconnect_backend.dto.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
@CrossOrigin(origins = "*", maxAge = 3600)
public class HealthController {

    @GetMapping("health")
    public ResponseEntity<ApiResponse<String>> health() {
        ApiResponse<String> response = new ApiResponse<>(
                true,
                "AgriConnect Backend API is running",
                "Server Status: Online"
        );
        return ResponseEntity.ok(response);
    }
}
