package com.agriconnect.agriconnect_backend.repository;

import com.agriconnect.agriconnect_backend.entity.ExpertService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExpertServiceRepository extends JpaRepository<ExpertService, Long> {
    List<ExpertService> findByIsActive(Boolean isActive);
    List<ExpertService> findByExpertId(Long expertId);
    List<ExpertService> findByTitleContainingIgnoreCase(String title);
}
