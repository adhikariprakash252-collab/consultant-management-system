package com.prakash.consultant_management_system.controller;

import com.prakash.consultant_management_system.dto.ConsultantDTO;
import com.prakash.consultant_management_system.service.ConsultantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/consultants")
@RequiredArgsConstructor
public class ConsultantRestController {

    private final ConsultantService consultantService;

    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllConsultants(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "DESC") String direction) {

        Sort.Direction sortDirection = Sort.Direction.fromString(direction.toUpperCase());
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, sortBy));
        Page<ConsultantDTO> consultantsPage = consultantService.getAllConsultantsPage(pageable);

        Map<String, Object> response = new HashMap<>();
        response.put("content", consultantsPage.getContent());
        response.put("pageNumber", consultantsPage.getNumber());
        response.put("pageSize", consultantsPage.getSize());
        response.put("totalElements", consultantsPage.getTotalElements());
        response.put("totalPages", consultantsPage.getTotalPages());
        response.put("isLast", consultantsPage.isLast());

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ConsultantDTO> getConsultantById(@PathVariable Long id) {
        ConsultantDTO consultant = consultantService.getConsultantById(id);
        return ResponseEntity.ok(consultant);
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> createConsultant(@Valid @RequestBody ConsultantDTO consultantDTO) {
        try {
            ConsultantDTO created = consultantService.createConsultant(consultantDTO);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Consultant created successfully");
            response.put("data", created);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (IllegalArgumentException e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateConsultant(@PathVariable Long id,
                                                               @Valid @RequestBody ConsultantDTO consultantDTO) {
        try {
            ConsultantDTO updated = consultantService.updateConsultant(id, consultantDTO);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Consultant updated successfully");
            response.put("data", updated);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteConsultant(@PathVariable Long id) {
        consultantService.deleteConsultant(id);
        Map<String, String> response = new HashMap<>();
        response.put("success", "true");
        response.put("message", "Consultant deleted successfully");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/search")
    public ResponseEntity<Map<String, Object>> searchConsultants(
            @RequestParam(required = false) String searchTerm,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "DESC") String direction) {

        Sort.Direction sortDirection = Sort.Direction.fromString(direction.toUpperCase());
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, sortBy));
        Page<ConsultantDTO> consultantsPage = consultantService.searchConsultants(searchTerm, pageable);

        Map<String, Object> response = new HashMap<>();
        response.put("content", consultantsPage.getContent());
        response.put("pageNumber", consultantsPage.getNumber());
        response.put("pageSize", consultantsPage.getSize());
        response.put("totalElements", consultantsPage.getTotalElements());
        response.put("totalPages", consultantsPage.getTotalPages());
        response.put("isLast", consultantsPage.isLast());
        response.put("searchTerm", searchTerm);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/count")
    public ResponseEntity<Map<String, Long>> getConsultantCount() {
        Map<String, Long> response = new HashMap<>();
        response.put("totalConsultants", consultantService.getTotalConsultants());
        return ResponseEntity.ok(response);
    }
}
