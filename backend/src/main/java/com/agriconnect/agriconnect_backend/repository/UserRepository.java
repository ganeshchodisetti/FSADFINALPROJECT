package com.agriconnect.agriconnect_backend.repository;

import com.agriconnect.agriconnect_backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    List<User> findByRole(User.UserRole role);
    List<User> findByIsActive(Boolean isActive);
    boolean existsByEmail(String email);
}
