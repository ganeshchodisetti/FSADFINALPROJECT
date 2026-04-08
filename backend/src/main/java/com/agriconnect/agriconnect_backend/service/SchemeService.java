package com.agriconnect.agriconnect_backend.service;

import com.agriconnect.agriconnect_backend.dto.SchemeDTO;
import com.agriconnect.agriconnect_backend.entity.Scheme;
import com.agriconnect.agriconnect_backend.exception.ResourceNotFoundException;
import com.agriconnect.agriconnect_backend.repository.SchemeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SchemeService {

    @Autowired
    private SchemeRepository schemeRepository;

    public SchemeDTO createScheme(SchemeDTO schemeDTO) {
        Scheme scheme = new Scheme();
        scheme.setTitle(schemeDTO.getTitle());
        scheme.setDescription(schemeDTO.getDescription());
        scheme.setImage(schemeDTO.getImage());
        scheme.setDetails(schemeDTO.getDetails());
        scheme.setEligibility(schemeDTO.getEligibility());
        scheme.setBenefits(schemeDTO.getBenefits());
        scheme.setApplicationProcess(schemeDTO.getApplicationProcess());
        scheme.setIsActive(true);

        Scheme savedScheme = schemeRepository.save(scheme);
        return convertToDTO(savedScheme);
    }

    public SchemeDTO getSchemeById(Long id) {
        Scheme scheme = schemeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Scheme not found with id: " + id));
        return convertToDTO(scheme);
    }

    public List<SchemeDTO> getAllSchemes() {
        return schemeRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<SchemeDTO> getActiveSchemes() {
        return schemeRepository.findByIsActive(true)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<SchemeDTO> searchSchemes(String keyword) {
        return schemeRepository.findByTitleContainingIgnoreCase(keyword)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public SchemeDTO updateScheme(Long id, SchemeDTO schemeDTO) {
        Scheme scheme = schemeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Scheme not found with id: " + id));

        scheme.setTitle(schemeDTO.getTitle());
        scheme.setDescription(schemeDTO.getDescription());
        scheme.setImage(schemeDTO.getImage());
        scheme.setDetails(schemeDTO.getDetails());
        scheme.setEligibility(schemeDTO.getEligibility());
        scheme.setBenefits(schemeDTO.getBenefits());
        scheme.setApplicationProcess(schemeDTO.getApplicationProcess());

        Scheme updatedScheme = schemeRepository.save(scheme);
        return convertToDTO(updatedScheme);
    }

    public void deleteScheme(Long id) {
        Scheme scheme = schemeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Scheme not found with id: " + id));
        schemeRepository.delete(scheme);
    }

    public void deactivateScheme(Long id) {
        Scheme scheme = schemeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Scheme not found with id: " + id));
        scheme.setIsActive(false);
        schemeRepository.save(scheme);
    }

    private SchemeDTO convertToDTO(Scheme scheme) {
        SchemeDTO dto = new SchemeDTO();
        dto.setId(scheme.getId());
        dto.setTitle(scheme.getTitle());
        dto.setDescription(scheme.getDescription());
        dto.setImage(scheme.getImage());
        dto.setDetails(scheme.getDetails());
        dto.setEligibility(scheme.getEligibility());
        dto.setBenefits(scheme.getBenefits());
        dto.setApplicationProcess(scheme.getApplicationProcess());
        dto.setIsActive(scheme.getIsActive());
        return dto;
    }
}
