package com.agriconnect.agriconnect_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponse {
    private Long userId;
    private String name;
    private String email;
    private String role;
    private String message;
    private Boolean success;
    private String token;  // JWT token for session management
    private Long expiresIn;  // Token expiration time in milliseconds
    private String phone;  // Additional user info
    private String address;
    private String profileImage;
}

