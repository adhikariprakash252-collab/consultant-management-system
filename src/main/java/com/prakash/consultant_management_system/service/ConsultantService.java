package com.prakash.consultant_management_system.service;

import com.prakash.consultant_management_system.dto.ConsultantDTO;
import com.prakash.consultant_management_system.entity.Consultant;
import com.prakash.consultant_management_system.exception.ConsultantNotFoundException;
import com.prakash.consultant_management_system.repository.ConsultantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ConsultantService {

    private final ConsultantRepository consultantRepository;

    public List<ConsultantDTO> getAllConsultants() {
        return consultantRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Page<ConsultantDTO> getAllConsultantsPage(Pageable pageable) {
        return consultantRepository.findAll(pageable)
                .map(this::convertToDTO);
    }

    public ConsultantDTO getConsultantById(Long id) {
        Consultant consultant = consultantRepository.findById(id)
                .orElseThrow(() -> new ConsultantNotFoundException("Consultant not found with id: " + id));
        return convertToDTO(consultant);
    }

    public ConsultantDTO createConsultant(ConsultantDTO consultantDTO) {
        validateEmail(null, consultantDTO.getEmail());

        Consultant consultant = new Consultant();
        consultant.setName(consultantDTO.getName());
        consultant.setEmail(consultantDTO.getEmail());
        consultant.setPhone(consultantDTO.getPhone());
        consultant.setTechnology(consultantDTO.getTechnology());
        consultant.setExperience(consultantDTO.getExperience());

        Consultant savedConsultant = consultantRepository.save(consultant);
        return convertToDTO(savedConsultant);
    }

    public ConsultantDTO updateConsultant(Long id, ConsultantDTO consultantDTO) {
        Consultant consultant = consultantRepository.findById(id)
                .orElseThrow(() -> new ConsultantNotFoundException("Consultant not found with id: " + id));

        // Validate email only if it's changed
        if (!consultant.getEmail().equals(consultantDTO.getEmail())) {
            validateEmail(id, consultantDTO.getEmail());
        }

        consultant.setName(consultantDTO.getName());
        consultant.setEmail(consultantDTO.getEmail());
        consultant.setPhone(consultantDTO.getPhone());
        consultant.setTechnology(consultantDTO.getTechnology());
        consultant.setExperience(consultantDTO.getExperience());

        Consultant updatedConsultant = consultantRepository.save(consultant);
        return convertToDTO(updatedConsultant);
    }

    public void deleteConsultant(Long id) {
        Consultant consultant = consultantRepository.findById(id)
                .orElseThrow(() -> new ConsultantNotFoundException("Consultant not found with id: " + id));
        consultantRepository.delete(consultant);
    }

    public Page<ConsultantDTO> searchConsultants(String searchTerm, Pageable pageable) {
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            return getAllConsultantsPage(pageable);
        }
        return consultantRepository.searchByNameOrTechnologyOrEmail(searchTerm, pageable)
                .map(this::convertToDTO);
    }

    public Page<ConsultantDTO> searchByName(String name, Pageable pageable) {
        return consultantRepository.findByNameIgnoreCase(name, pageable)
                .map(this::convertToDTO);
    }

    public Page<ConsultantDTO> searchByTechnology(String technology, Pageable pageable) {
        return consultantRepository.findByTechnologyIgnoreCase(technology, pageable)
                .map(this::convertToDTO);
    }

    public long getTotalConsultants() {
        return consultantRepository.count();
    }

    private void validateEmail(Long consultantId, String email) {
        var existingConsultant = consultantRepository.findByEmail(email);
        if (existingConsultant.isPresent()) {
            if (consultantId == null || !existingConsultant.get().getId().equals(consultantId)) {
                throw new IllegalArgumentException("Email already exists");
            }
        }
    }

    private ConsultantDTO convertToDTO(Consultant consultant) {
        return ConsultantDTO.builder()
                .id(consultant.getId())
                .name(consultant.getName())
                .email(consultant.getEmail())
                .phone(consultant.getPhone())
                .technology(consultant.getTechnology())
                .experience(consultant.getExperience())
                .createdAt(consultant.getCreatedAt())
                .updatedAt(consultant.getUpdatedAt())
                .build();
    }
}
