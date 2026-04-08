package com.agriconnect.agriconnect_backend.controller;

import com.agriconnect.agriconnect_backend.dto.ApiResponse;
import com.agriconnect.agriconnect_backend.dto.ExpertServiceDTO;
import com.agriconnect.agriconnect_backend.service.ExpertServiceImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/expert-services")
@CrossOrigin(origins = "*", maxAge = 3600)
public class ExpertServiceController {

    @Autowired
    private ExpertServiceImpl expertService;

    @PostMapping
    public ResponseEntity<ApiResponse<ExpertServiceDTO>> createService(@Valid @RequestBody ExpertServiceDTO serviceDTO) {
        ExpertServiceDTO createdService = expertService.createService(serviceDTO);
        ApiResponse<ExpertServiceDTO> response = new ApiResponse<>(true, "Service created successfully", createdService);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ExpertServiceDTO>> getServiceById(@PathVariable Long id) {
        ExpertServiceDTO serviceDTO = expertService.getServiceById(id);
        ApiResponse<ExpertServiceDTO> response = new ApiResponse<>(true, "Service retrieved successfully", serviceDTO);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ExpertServiceDTO>>> getAllServices() {
        List<ExpertServiceDTO> services = expertService.getAllServices();
        ApiResponse<List<ExpertServiceDTO>> response = new ApiResponse<>(true, "Services retrieved successfully", services);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/active/all")
    public ResponseEntity<ApiResponse<List<ExpertServiceDTO>>> getActiveServices() {
        List<ExpertServiceDTO> services = expertService.getActiveServices();
        ApiResponse<List<ExpertServiceDTO>> response = new ApiResponse<>(true, "Active services retrieved successfully", services);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/expert/{expertId}")
    public ResponseEntity<ApiResponse<List<ExpertServiceDTO>>> getServicesByExpertId(@PathVariable Long expertId) {
        List<ExpertServiceDTO> services = expertService.getServicesByExpertId(expertId);
        ApiResponse<List<ExpertServiceDTO>> response = new ApiResponse<>(true, "Services retrieved successfully", services);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/search/{keyword}")
    public ResponseEntity<ApiResponse<List<ExpertServiceDTO>>> searchServices(@PathVariable String keyword) {
        List<ExpertServiceDTO> services = expertService.searchServices(keyword);
        ApiResponse<List<ExpertServiceDTO>> response = new ApiResponse<>(true, "Services retrieved successfully", services);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ExpertServiceDTO>> updateService(@PathVariable Long id, @Valid @RequestBody ExpertServiceDTO serviceDTO) {
        ExpertServiceDTO updatedService = expertService.updateService(id, serviceDTO);
        ApiResponse<ExpertServiceDTO> response = new ApiResponse<>(true, "Service updated successfully", updatedService);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteService(@PathVariable Long id) {
        expertService.deleteService(id);
        ApiResponse<String> response = new ApiResponse<>(true, "Service deleted successfully", null);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/deactivate")
    public ResponseEntity<ApiResponse<String>> deactivateService(@PathVariable Long id) {
        expertService.deactivateService(id);
        ApiResponse<String> response = new ApiResponse<>(true, "Service deactivated successfully", null);
        return ResponseEntity.ok(response);
    }
}
