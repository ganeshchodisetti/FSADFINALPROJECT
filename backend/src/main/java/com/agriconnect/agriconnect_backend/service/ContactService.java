package com.agriconnect.agriconnect_backend.service;

import com.agriconnect.agriconnect_backend.dto.ContactDTO;
import com.agriconnect.agriconnect_backend.entity.Contact;
import com.agriconnect.agriconnect_backend.exception.ResourceNotFoundException;
import com.agriconnect.agriconnect_backend.repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ContactService {

    @Autowired
    private ContactRepository contactRepository;

    public ContactDTO createContact(ContactDTO contactDTO) {
        Contact contact = new Contact();
        contact.setName(contactDTO.getName());
        contact.setEmail(contactDTO.getEmail());
        contact.setMessage(contactDTO.getMessage());
        contact.setSubject(contactDTO.getSubject());
        contact.setStatus(Contact.ContactStatus.PENDING);

        Contact savedContact = contactRepository.save(contact);
        return convertToDTO(savedContact);
    }

    public ContactDTO getContactById(Long id) {
        Contact contact = contactRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contact message not found with id: " + id));
        return convertToDTO(contact);
    }

    public List<ContactDTO> getAllContacts() {
        return contactRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<ContactDTO> getContactsByStatus(String status) {
        Contact.ContactStatus contactStatus = Contact.ContactStatus.valueOf(status.toUpperCase());
        return contactRepository.findByStatus(contactStatus)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<ContactDTO> getPendingContacts() {
        return contactRepository.findByStatus(Contact.ContactStatus.PENDING)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public ContactDTO replyToContact(Long id, String reply) {
        Contact contact = contactRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contact message not found with id: " + id));

        contact.setAdminReply(reply);
        contact.setStatus(Contact.ContactStatus.REPLIED);

        Contact updatedContact = contactRepository.save(contact);
        return convertToDTO(updatedContact);
    }

    public ContactDTO markAsReviewed(Long id) {
        Contact contact = contactRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contact message not found with id: " + id));

        contact.setStatus(Contact.ContactStatus.REVIEWED);

        Contact updatedContact = contactRepository.save(contact);
        return convertToDTO(updatedContact);
    }

    public void deleteContact(Long id) {
        Contact contact = contactRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contact message not found with id: " + id));
        contactRepository.delete(contact);
    }

    private ContactDTO convertToDTO(Contact contact) {
        ContactDTO dto = new ContactDTO();
        dto.setId(contact.getId());
        dto.setName(contact.getName());
        dto.setEmail(contact.getEmail());
        dto.setMessage(contact.getMessage());
        dto.setSubject(contact.getSubject());
        dto.setStatus(contact.getStatus().name());
        dto.setAdminReply(contact.getAdminReply());
        return dto;
    }
}
