package com.agriconnect.agriconnect_backend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequest {
    @NotBlank(message = "ID (Email) is required")
    private String id;  // Can be email or username

    @NotBlank(message = "Password is required")
    private String password;

    private Boolean rememberMe = false;  // Advanced feature
}
