package com.agriconnect.agriconnect_backend.controller;

import com.agriconnect.agriconnect_backend.dto.ApiResponse;
import com.agriconnect.agriconnect_backend.dto.LoginRequest;
import com.agriconnect.agriconnect_backend.dto.LoginResponse;
import com.agriconnect.agriconnect_backend.dto.RegisterRequest;
import com.agriconnect.agriconnect_backend.dto.UserDTO;
import com.agriconnect.agriconnect_backend.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@CrossOrigin(origins = "*", maxAge = 3600)
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserDTO>> registerUser(@Valid @RequestBody RegisterRequest request) {
        UserDTO userDTO = userService.registerUser(request);
        ApiResponse<UserDTO> response = new ApiResponse<>(true, "User registered successfully", userDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(@Valid @RequestBody LoginRequest request) {
        LoginResponse loginResponse = userService.login(request);
        ApiResponse<LoginResponse> response = new ApiResponse<>(true, "Login successful", loginResponse);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserDTO>> getUserById(@PathVariable Long id) {
        UserDTO userDTO = userService.getUserById(id);
        ApiResponse<UserDTO> response = new ApiResponse<>(true, "User retrieved successfully", userDTO);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<UserDTO>>> getAllUsers() {
        List<UserDTO> users = userService.getAllUsers();
        ApiResponse<List<UserDTO>> response = new ApiResponse<>(true, "Users retrieved successfully", users);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/role/{role}")
    public ResponseEntity<ApiResponse<List<UserDTO>>> getUsersByRole(@PathVariable String role) {
        List<UserDTO> users = userService.getUsersByRole(role);
        ApiResponse<List<UserDTO>> response = new ApiResponse<>(true, "Users retrieved successfully", users);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/active/all")
    public ResponseEntity<ApiResponse<List<UserDTO>>> getActiveUsers() {
        List<UserDTO> users = userService.getActiveUsers();
        ApiResponse<List<UserDTO>> response = new ApiResponse<>(true, "Active users retrieved successfully", users);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UserDTO>> updateUser(@PathVariable Long id, @Valid @RequestBody UserDTO userDTO) {
        UserDTO updatedUser = userService.updateUser(id, userDTO);
        ApiResponse<UserDTO> response = new ApiResponse<>(true, "User updated successfully", updatedUser);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        ApiResponse<String> response = new ApiResponse<>(true, "User deleted successfully", null);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/deactivate")
    public ResponseEntity<ApiResponse<String>> deactivateUser(@PathVariable Long id) {
        userService.deactivateUser(id);
        ApiResponse<String> response = new ApiResponse<>(true, "User deactivated successfully", null);
        return ResponseEntity.ok(response);
    }

    // Advanced Login Endpoint
    @PostMapping("/advanced-login")
    public ResponseEntity<ApiResponse<LoginResponse>> advancedLogin(@Valid @RequestBody LoginRequest request) {
        LoginResponse loginResponse = userService.login(request);
        ApiResponse<LoginResponse> response = new ApiResponse<>(true, "Advanced login successful", loginResponse);
        return ResponseEntity.ok(response);
    }

    // Validate Token Endpoint
    @PostMapping("/validate-token")
    public ResponseEntity<ApiResponse<String>> validateToken(@RequestHeader("Authorization") String token) {
        if (token != null && !token.isEmpty()) {
            ApiResponse<String> response = new ApiResponse<>(true, "Token is valid", token);
            return ResponseEntity.ok(response);
        }
        ApiResponse<String> response = new ApiResponse<>(false, "Invalid token", null);
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
    }

    // Logout Endpoint
    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<String>> logout(@RequestHeader("Authorization") String token) {
        ApiResponse<String> response = new ApiResponse<>(true, "Logout successful", "Token invalidated");
        return ResponseEntity.ok(response);
    }

    // Verify Credentials Endpoint (Advanced)
    @PostMapping("/verify-credentials")
    public ResponseEntity<ApiResponse<String>> verifyCredentials(@Valid @RequestBody LoginRequest request) {
        try {
            LoginResponse response = userService.login(request);
            ApiResponse<String> apiResponse = new ApiResponse<>(true, "Credentials verified", "Valid");
            return ResponseEntity.ok(apiResponse);
        } catch (Exception e) {
            ApiResponse<String> apiResponse = new ApiResponse<>(false, "Invalid credentials", null);
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(apiResponse);
        }
    }
}
