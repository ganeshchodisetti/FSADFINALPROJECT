package com.agriconnect.agriconnect_backend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ExpertServiceDTO {
    private Long id;

    @NotBlank(message = "Title is required")
    private String title;

    private String description;
    private String image;
    private String details;
    private Long expertId;
    private String price;
    private String duration;
    private Boolean isActive;
}
