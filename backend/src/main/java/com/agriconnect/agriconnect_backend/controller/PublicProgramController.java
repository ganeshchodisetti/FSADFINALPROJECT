package com.agriconnect.agriconnect_backend.controller;

import com.agriconnect.agriconnect_backend.dto.ApiResponse;
import com.agriconnect.agriconnect_backend.dto.PublicProgramDTO;
import com.agriconnect.agriconnect_backend.service.PublicProgramService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/public-programs")
@CrossOrigin(origins = "*", maxAge = 3600)
public class PublicProgramController {

    @Autowired
    private PublicProgramService programService;

    @PostMapping
    public ResponseEntity<ApiResponse<PublicProgramDTO>> createProgram(@Valid @RequestBody PublicProgramDTO programDTO) {
        PublicProgramDTO createdProgram = programService.createProgram(programDTO);
        ApiResponse<PublicProgramDTO> response = new ApiResponse<>(true, "Program created successfully", createdProgram);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PublicProgramDTO>> getProgramById(@PathVariable Long id) {
        PublicProgramDTO programDTO = programService.getProgramById(id);
        ApiResponse<PublicProgramDTO> response = new ApiResponse<>(true, "Program retrieved successfully", programDTO);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<PublicProgramDTO>>> getAllPrograms() {
        List<PublicProgramDTO> programs = programService.getAllPrograms();
        ApiResponse<List<PublicProgramDTO>> response = new ApiResponse<>(true, "Programs retrieved successfully", programs);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/active/all")
    public ResponseEntity<ApiResponse<List<PublicProgramDTO>>> getActivePrograms() {
        List<PublicProgramDTO> programs = programService.getActivePrograms();
        ApiResponse<List<PublicProgramDTO>> response = new ApiResponse<>(true, "Active programs retrieved successfully", programs);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/search/{keyword}")
    public ResponseEntity<ApiResponse<List<PublicProgramDTO>>> searchPrograms(@PathVariable String keyword) {
        List<PublicProgramDTO> programs = programService.searchPrograms(keyword);
        ApiResponse<List<PublicProgramDTO>> response = new ApiResponse<>(true, "Programs retrieved successfully", programs);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<PublicProgramDTO>> updateProgram(@PathVariable Long id, @Valid @RequestBody PublicProgramDTO programDTO) {
        PublicProgramDTO updatedProgram = programService.updateProgram(id, programDTO);
        ApiResponse<PublicProgramDTO> response = new ApiResponse<>(true, "Program updated successfully", updatedProgram);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteProgram(@PathVariable Long id) {
        programService.deleteProgram(id);
        ApiResponse<String> response = new ApiResponse<>(true, "Program deleted successfully", null);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/deactivate")
    public ResponseEntity<ApiResponse<String>> deactivateProgram(@PathVariable Long id) {
        programService.deactivateProgram(id);
        ApiResponse<String> response = new ApiResponse<>(true, "Program deactivated successfully", null);
        return ResponseEntity.ok(response);
    }
}
