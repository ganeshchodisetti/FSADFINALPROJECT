package com.agriconnect.agriconnect_backend.service;

import com.agriconnect.agriconnect_backend.dto.ExpertServiceDTO;
import com.agriconnect.agriconnect_backend.entity.ExpertService;
import com.agriconnect.agriconnect_backend.entity.User;
import com.agriconnect.agriconnect_backend.exception.ResourceNotFoundException;
import com.agriconnect.agriconnect_backend.repository.ExpertServiceRepository;
import com.agriconnect.agriconnect_backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ExpertServiceImpl {

    @Autowired
    private ExpertServiceRepository serviceRepository;

    @Autowired
    private UserRepository userRepository;

    public ExpertServiceDTO createService(ExpertServiceDTO serviceDTO) {
        ExpertService service = new ExpertService();
        service.setTitle(serviceDTO.getTitle());
        service.setDescription(serviceDTO.getDescription());
        service.setImage(serviceDTO.getImage());
        service.setDetails(serviceDTO.getDetails());
        service.setPrice(serviceDTO.getPrice());
        service.setDuration(serviceDTO.getDuration());

        if (serviceDTO.getExpertId() != null) {
            User expert = userRepository.findById(serviceDTO.getExpertId())
                    .orElseThrow(() -> new ResourceNotFoundException("Expert not found"));
            service.setExpert(expert);
        }

        service.setIsActive(true);
        ExpertService savedService = serviceRepository.save(service);
        return convertToDTO(savedService);
    }

    public ExpertServiceDTO getServiceById(Long id) {
        ExpertService service = serviceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Service not found with id: " + id));
        return convertToDTO(service);
    }

    public List<ExpertServiceDTO> getAllServices() {
        return serviceRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<ExpertServiceDTO> getActiveServices() {
        return serviceRepository.findByIsActive(true)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<ExpertServiceDTO> getServicesByExpertId(Long expertId) {
        return serviceRepository.findByExpertId(expertId)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<ExpertServiceDTO> searchServices(String keyword) {
        return serviceRepository.findByTitleContainingIgnoreCase(keyword)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public ExpertServiceDTO updateService(Long id, ExpertServiceDTO serviceDTO) {
        ExpertService service = serviceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Service not found with id: " + id));

        service.setTitle(serviceDTO.getTitle());
        service.setDescription(serviceDTO.getDescription());
        service.setImage(serviceDTO.getImage());
        service.setDetails(serviceDTO.getDetails());
        service.setPrice(serviceDTO.getPrice());
        service.setDuration(serviceDTO.getDuration());

        ExpertService updatedService = serviceRepository.save(service);
        return convertToDTO(updatedService);
    }

    public void deleteService(Long id) {
        ExpertService service = serviceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Service not found with id: " + id));
        serviceRepository.delete(service);
    }

    public void deactivateService(Long id) {
        ExpertService service = serviceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Service not found with id: " + id));
        service.setIsActive(false);
        serviceRepository.save(service);
    }

    private ExpertServiceDTO convertToDTO(ExpertService service) {
        ExpertServiceDTO dto = new ExpertServiceDTO();
        dto.setId(service.getId());
        dto.setTitle(service.getTitle());
        dto.setDescription(service.getDescription());
        dto.setImage(service.getImage());
        dto.setDetails(service.getDetails());
        dto.setPrice(service.getPrice());
        dto.setDuration(service.getDuration());
        if (service.getExpert() != null) {
            dto.setExpertId(service.getExpert().getId());
        }
        dto.setIsActive(service.getIsActive());
        return dto;
    }
}
