package com.agriconnect.agriconnect_backend.controller;

import com.agriconnect.agriconnect_backend.dto.ApiResponse;
import com.agriconnect.agriconnect_backend.dto.ContactDTO;
import com.agriconnect.agriconnect_backend.service.ContactService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contacts")
@CrossOrigin(origins = "*", maxAge = 3600)
public class ContactController {

    @Autowired
    private ContactService contactService;

    @PostMapping
    public ResponseEntity<ApiResponse<ContactDTO>> createContact(@Valid @RequestBody ContactDTO contactDTO) {
        ContactDTO createdContact = contactService.createContact(contactDTO);
        ApiResponse<ContactDTO> response = new ApiResponse<>(true, "Contact message submitted successfully", createdContact);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ContactDTO>> getContactById(@PathVariable Long id) {
        ContactDTO contactDTO = contactService.getContactById(id);
        ApiResponse<ContactDTO> response = new ApiResponse<>(true, "Contact message retrieved successfully", contactDTO);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ContactDTO>>> getAllContacts() {
        List<ContactDTO> contacts = contactService.getAllContacts();
        ApiResponse<List<ContactDTO>> response = new ApiResponse<>(true, "Contact messages retrieved successfully", contacts);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<ApiResponse<List<ContactDTO>>> getContactsByStatus(@PathVariable String status) {
        List<ContactDTO> contacts = contactService.getContactsByStatus(status);
        ApiResponse<List<ContactDTO>> response = new ApiResponse<>(true, "Contact messages retrieved successfully", contacts);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/pending/all")
    public ResponseEntity<ApiResponse<List<ContactDTO>>> getPendingContacts() {
        List<ContactDTO> contacts = contactService.getPendingContacts();
        ApiResponse<List<ContactDTO>> response = new ApiResponse<>(true, "Pending contact messages retrieved successfully", contacts);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/reply")
    public ResponseEntity<ApiResponse<ContactDTO>> replyToContact(@PathVariable Long id, @RequestBody String reply) {
        ContactDTO updatedContact = contactService.replyToContact(id, reply);
        ApiResponse<ContactDTO> response = new ApiResponse<>(true, "Reply sent successfully", updatedContact);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/mark-reviewed")
    public ResponseEntity<ApiResponse<ContactDTO>> markAsReviewed(@PathVariable Long id) {
        ContactDTO updatedContact = contactService.markAsReviewed(id);
        ApiResponse<ContactDTO> response = new ApiResponse<>(true, "Contact marked as reviewed", updatedContact);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteContact(@PathVariable Long id) {
        contactService.deleteContact(id);
        ApiResponse<String> response = new ApiResponse<>(true, "Contact message deleted successfully", null);
        return ResponseEntity.ok(response);
    }
}
