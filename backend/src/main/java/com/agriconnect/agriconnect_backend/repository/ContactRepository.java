package com.agriconnect.agriconnect_backend.repository;

import com.agriconnect.agriconnect_backend.entity.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContactRepository extends JpaRepository<Contact, Long> {
    List<Contact> findByStatus(Contact.ContactStatus status);
    List<Contact> findByEmailIgnoreCase(String email);
}
