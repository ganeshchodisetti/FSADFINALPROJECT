package com.agriconnect.agriconnect_backend.controller;

import com.agriconnect.agriconnect_backend.dto.ApiResponse;
import com.agriconnect.agriconnect_backend.dto.SchemeDTO;
import com.agriconnect.agriconnect_backend.service.SchemeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/schemes")
@CrossOrigin(origins = "*", maxAge = 3600)
public class SchemeController {

    @Autowired
    private SchemeService schemeService;

    @PostMapping
    public ResponseEntity<ApiResponse<SchemeDTO>> createScheme(@Valid @RequestBody SchemeDTO schemeDTO) {
        SchemeDTO createdScheme = schemeService.createScheme(schemeDTO);
        ApiResponse<SchemeDTO> response = new ApiResponse<>(true, "Scheme created successfully", createdScheme);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<SchemeDTO>> getSchemeById(@PathVariable Long id) {
        SchemeDTO schemeDTO = schemeService.getSchemeById(id);
        ApiResponse<SchemeDTO> response = new ApiResponse<>(true, "Scheme retrieved successfully", schemeDTO);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<SchemeDTO>>> getAllSchemes() {
        List<SchemeDTO> schemes = schemeService.getAllSchemes();
        ApiResponse<List<SchemeDTO>> response = new ApiResponse<>(true, "Schemes retrieved successfully", schemes);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/active/all")
    public ResponseEntity<ApiResponse<List<SchemeDTO>>> getActiveSchemes() {
        List<SchemeDTO> schemes = schemeService.getActiveSchemes();
        ApiResponse<List<SchemeDTO>> response = new ApiResponse<>(true, "Active schemes retrieved successfully", schemes);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/search/{keyword}")
    public ResponseEntity<ApiResponse<List<SchemeDTO>>> searchSchemes(@PathVariable String keyword) {
        List<SchemeDTO> schemes = schemeService.searchSchemes(keyword);
        ApiResponse<List<SchemeDTO>> response = new ApiResponse<>(true, "Schemes retrieved successfully", schemes);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<SchemeDTO>> updateScheme(@PathVariable Long id, @Valid @RequestBody SchemeDTO schemeDTO) {
        SchemeDTO updatedScheme = schemeService.updateScheme(id, schemeDTO);
        ApiResponse<SchemeDTO> response = new ApiResponse<>(true, "Scheme updated successfully", updatedScheme);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteScheme(@PathVariable Long id) {
        schemeService.deleteScheme(id);
        ApiResponse<String> response = new ApiResponse<>(true, "Scheme deleted successfully", null);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/deactivate")
    public ResponseEntity<ApiResponse<String>> deactivateScheme(@PathVariable Long id) {
        schemeService.deactivateScheme(id);
        ApiResponse<String> response = new ApiResponse<>(true, "Scheme deactivated successfully", null);
        return ResponseEntity.ok(response);
    }
}
