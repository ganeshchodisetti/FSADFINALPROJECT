package com.agriconnect.agriconnect_backend.service;

import com.agriconnect.agriconnect_backend.dto.PublicProgramDTO;
import com.agriconnect.agriconnect_backend.entity.PublicProgram;
import com.agriconnect.agriconnect_backend.exception.ResourceNotFoundException;
import com.agriconnect.agriconnect_backend.repository.PublicProgramRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PublicProgramService {

    @Autowired
    private PublicProgramRepository programRepository;

    public PublicProgramDTO createProgram(PublicProgramDTO programDTO) {
        PublicProgram program = new PublicProgram();
        program.setTitle(programDTO.getTitle());
        program.setDescription(programDTO.getDescription());
        program.setImage(programDTO.getImage());
        program.setDetails(programDTO.getDetails());
        program.setLocation(programDTO.getLocation());
        program.setDate(programDTO.getDate());
        program.setOrganizer(programDTO.getOrganizer());
        program.setIsActive(true);

        PublicProgram savedProgram = programRepository.save(program);
        return convertToDTO(savedProgram);
    }

    public PublicProgramDTO getProgramById(Long id) {
        PublicProgram program = programRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Program not found with id: " + id));
        return convertToDTO(program);
    }

    public List<PublicProgramDTO> getAllPrograms() {
        return programRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<PublicProgramDTO> getActivePrograms() {
        return programRepository.findByIsActive(true)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<PublicProgramDTO> searchPrograms(String keyword) {
        return programRepository.findByTitleContainingIgnoreCase(keyword)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public PublicProgramDTO updateProgram(Long id, PublicProgramDTO programDTO) {
        PublicProgram program = programRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Program not found with id: " + id));

        program.setTitle(programDTO.getTitle());
        program.setDescription(programDTO.getDescription());
        program.setImage(programDTO.getImage());
        program.setDetails(programDTO.getDetails());
        program.setLocation(programDTO.getLocation());
        program.setDate(programDTO.getDate());
        program.setOrganizer(programDTO.getOrganizer());

        PublicProgram updatedProgram = programRepository.save(program);
        return convertToDTO(updatedProgram);
    }

    public void deleteProgram(Long id) {
        PublicProgram program = programRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Program not found with id: " + id));
        programRepository.delete(program);
    }

    public void deactivateProgram(Long id) {
        PublicProgram program = programRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Program not found with id: " + id));
        program.setIsActive(false);
        programRepository.save(program);
    }

    private PublicProgramDTO convertToDTO(PublicProgram program) {
        PublicProgramDTO dto = new PublicProgramDTO();
        dto.setId(program.getId());
        dto.setTitle(program.getTitle());
        dto.setDescription(program.getDescription());
        dto.setImage(program.getImage());
        dto.setDetails(program.getDetails());
        dto.setLocation(program.getLocation());
        dto.setDate(program.getDate());
        dto.setOrganizer(program.getOrganizer());
        dto.setIsActive(program.getIsActive());
        return dto;
    }
}
