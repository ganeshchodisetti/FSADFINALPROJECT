package com.agriconnect.agriconnect_backend.dto;

import com.agriconnect.agriconnect_backend.entity.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    private Long id;
    private String email;
    private String name;
    private String role;
    private String phone;
    private String address;
    private String profileImage;
    private LocalDateTime createdAt;
    private Boolean isActive;

    public static UserDTO from(User user) {
        return new UserDTO(
                user.getId(),
                user.getEmail(),
                user.getName(),
                user.getRole().name(),
                user.getPhone(),
                user.getAddress(),
                user.getProfileImage(),
                user.getCreatedAt(),
                user.getIsActive()
        );
    }
}
