package com.agriconnect.agriconnect_backend.repository;

import com.agriconnect.agriconnect_backend.entity.Scheme;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SchemeRepository extends JpaRepository<Scheme, Long> {
    List<Scheme> findByIsActive(Boolean isActive);
    List<Scheme> findByTitleContainingIgnoreCase(String title);
}
