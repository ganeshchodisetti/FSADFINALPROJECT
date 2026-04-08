package com.agriconnect.agriconnect_backend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SchemeDTO {
    private Long id;

    @NotBlank(message = "Title is required")
    private String title;

    private String description;
    private String image;
    private String details;
    private String eligibility;
    private String benefits;
    private String applicationProcess;
    private Boolean isActive;
}
