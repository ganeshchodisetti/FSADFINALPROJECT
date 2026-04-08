package com.agriconnect.agriconnect_backend.service;

import com.agriconnect.agriconnect_backend.dto.LoginRequest;
import com.agriconnect.agriconnect_backend.dto.LoginResponse;
import com.agriconnect.agriconnect_backend.dto.RegisterRequest;
import com.agriconnect.agriconnect_backend.dto.UserDTO;
import com.agriconnect.agriconnect_backend.entity.User;
import com.agriconnect.agriconnect_backend.exception.InvalidCredentialsException;
import com.agriconnect.agriconnect_backend.exception.ResourceNotFoundException;
import com.agriconnect.agriconnect_backend.exception.UserAlreadyExistsException;
import com.agriconnect.agriconnect_backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public UserDTO registerUser(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new UserAlreadyExistsException("Email already registered: " + request.getEmail());
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setRole(User.UserRole.valueOf(request.getRole().toUpperCase()));
        user.setPhone(request.getPhone());
        user.setAddress(request.getAddress());
        user.setIsActive(true);

        User savedUser = userRepository.save(user);
        return UserDTO.from(savedUser);
    }

    public LoginResponse login(LoginRequest request) {
        // Find user by email (since id field can contain email)
        User user = userRepository.findByEmail(request.getId())
                .orElseThrow(() -> new InvalidCredentialsException("Invalid ID or password"));

        // Verify password
        if (!user.getPassword().equals(request.getPassword())) {
            throw new InvalidCredentialsException("Invalid ID or password");
        }

        // Check if user is active
        if (!user.getIsActive()) {
            throw new InvalidCredentialsException("User account is inactive");
        }

        // Generate simple JWT token (Format: userId-timestamp-role)
        long currentTime = System.currentTimeMillis();
        long expiryTime = currentTime + (24 * 60 * 60 * 1000); // 24 hours
        String token = user.getId() + "-" + currentTime + "-" + user.getRole().name();

        return new LoginResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole().name(),
                "Login successful",
                true,
                token,
                expiryTime,
                user.getPhone(),
                user.getAddress(),
                user.getProfileImage()
        );
    }

    public UserDTO getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        return UserDTO.from(user);
    }

    public UserDTO updateUser(Long id, UserDTO userDTO) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

        user.setName(userDTO.getName());
        user.setPhone(userDTO.getPhone());
        user.setAddress(userDTO.getAddress());
        user.setProfileImage(userDTO.getProfileImage());

        User updatedUser = userRepository.save(user);
        return UserDTO.from(updatedUser);
    }

    public List<UserDTO> getUsersByRole(String role) {
        return userRepository.findByRole(User.UserRole.valueOf(role.toUpperCase()))
                .stream()
                .map(UserDTO::from)
                .collect(Collectors.toList());
    }

    public List<UserDTO> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(UserDTO::from)
                .collect(Collectors.toList());
    }

    public List<UserDTO> getActiveUsers() {
        return userRepository.findByIsActive(true)
                .stream()
                .map(UserDTO::from)
                .collect(Collectors.toList());
    }

    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        userRepository.delete(user);
    }

    public void deactivateUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        user.setIsActive(false);
        userRepository.save(user);
    }
}
