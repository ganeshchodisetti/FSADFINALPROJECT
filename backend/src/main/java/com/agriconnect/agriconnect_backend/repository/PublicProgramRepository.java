package com.agriconnect.agriconnect_backend.repository;

import com.agriconnect.agriconnect_backend.entity.PublicProgram;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PublicProgramRepository extends JpaRepository<PublicProgram, Long> {
    List<PublicProgram> findByIsActive(Boolean isActive);
    List<PublicProgram> findByTitleContainingIgnoreCase(String title);
}
