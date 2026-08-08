package com.prakash.consultant_management_system.service;

import com.prakash.consultant_management_system.dto.ConsultantDTO;
import com.prakash.consultant_management_system.entity.Consultant;
import com.prakash.consultant_management_system.exception.ConsultantNotFoundException;
import com.prakash.consultant_management_system.repository.ConsultantRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.Arrays;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ConsultantServiceTest {

    @Mock
    private ConsultantRepository consultantRepository;

    @InjectMocks
    private ConsultantService consultantService;

    private Consultant testConsultant;
    private ConsultantDTO testConsultantDTO;

    @BeforeEach
    void setUp() {
        testConsultant = new Consultant();
        testConsultant.setId(1L);
        testConsultant.setName("John Doe");
        testConsultant.setEmail("john@example.com");
        testConsultant.setPhone("1234567890");
        testConsultant.setTechnology("Java");
        testConsultant.setExperience(5);

        testConsultantDTO = ConsultantDTO.builder()
                .id(1L)
                .name("John Doe")
                .email("john@example.com")
                .phone("1234567890")
                .technology("Java")
                .experience(5)
                .build();
    }

    @Test
    void testCreateConsultant_Success() {
        when(consultantRepository.findByEmail(anyString())).thenReturn(Optional.empty());
        when(consultantRepository.save(any(Consultant.class))).thenReturn(testConsultant);

        ConsultantDTO result = consultantService.createConsultant(testConsultantDTO);

        assertNotNull(result);
        assertEquals("John Doe", result.getName());
        assertEquals("john@example.com", result.getEmail());
        verify(consultantRepository, times(1)).save(any(Consultant.class));
    }

    @Test
    void testCreateConsultant_DuplicateEmail() {
        when(consultantRepository.findByEmail(anyString())).thenReturn(Optional.of(testConsultant));

        assertThrows(IllegalArgumentException.class, () -> {
            consultantService.createConsultant(testConsultantDTO);
        });

        verify(consultantRepository, never()).save(any(Consultant.class));
    }

    @Test
    void testGetConsultantById_Success() {
        when(consultantRepository.findById(1L)).thenReturn(Optional.of(testConsultant));

        ConsultantDTO result = consultantService.getConsultantById(1L);

        assertNotNull(result);
        assertEquals("John Doe", result.getName());
        verify(consultantRepository, times(1)).findById(1L);
    }

    @Test
    void testGetConsultantById_NotFound() {
        when(consultantRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(ConsultantNotFoundException.class, () -> {
            consultantService.getConsultantById(999L);
        });
    }

    @Test
    void testUpdateConsultant_Success() {
        when(consultantRepository.findById(1L)).thenReturn(Optional.of(testConsultant));
        //when(consultantRepository.findByEmail("john@example.com")).thenReturn(Optional.of(testConsultant));
        when(consultantRepository.save(any(Consultant.class))).thenReturn(testConsultant);

        ConsultantDTO updatedDTO = ConsultantDTO.builder()
                .name("Jane Doe")
                .email("john@example.com")
                .phone("9876543210")
                .technology("Python")
                .experience(7)
                .build();

        ConsultantDTO result = consultantService.updateConsultant(1L, updatedDTO);

        assertNotNull(result);
        verify(consultantRepository, times(1)).save(any(Consultant.class));
    }

    @Test
    void testDeleteConsultant_Success() {
        when(consultantRepository.findById(1L)).thenReturn(Optional.of(testConsultant));

        assertDoesNotThrow(() -> consultantService.deleteConsultant(1L));
        verify(consultantRepository, times(1)).delete(testConsultant);
    }

    @Test
    void testDeleteConsultant_NotFound() {
        when(consultantRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(ConsultantNotFoundException.class, () -> {
            consultantService.deleteConsultant(999L);
        });
    }

    @Test
    void testGetTotalConsultants() {
        when(consultantRepository.count()).thenReturn(10L);

        long total = consultantService.getTotalConsultants();

        assertEquals(10L, total);
        verify(consultantRepository, times(1)).count();
    }

    @Test
    void testSearchConsultants() {
        Pageable pageable = PageRequest.of(0, 10);
        Page<Consultant> page = new PageImpl<>(Arrays.asList(testConsultant));

        when(consultantRepository.searchByNameOrTechnologyOrEmail("java", pageable)).thenReturn(page);

        Page<ConsultantDTO> result = consultantService.searchConsultants("java", pageable);

        assertNotNull(result);
        assertEquals(1, result.getTotalElements());
        verify(consultantRepository, times(1)).searchByNameOrTechnologyOrEmail("java", pageable);
    }
}
