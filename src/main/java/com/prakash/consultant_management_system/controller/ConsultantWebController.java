package com.prakash.consultant_management_system.controller;

import com.prakash.consultant_management_system.dto.ConsultantDTO;
import com.prakash.consultant_management_system.service.ConsultantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/")
@RequiredArgsConstructor
public class ConsultantWebController {

    private final ConsultantService consultantService;

    @GetMapping
    public String dashboard(Model model) {
        long totalConsultants = consultantService.getTotalConsultants();
        model.addAttribute("totalConsultants", totalConsultants);
        return "index";
    }

    @GetMapping("/consultants")
    public String listConsultants(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "DESC") Sort.Direction direction,
            Model model) {

        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
        Page<ConsultantDTO> consultantsPage = consultantService.getAllConsultantsPage(pageable);

        model.addAttribute("consultants", consultantsPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", consultantsPage.getTotalPages());
        model.addAttribute("totalElements", consultantsPage.getTotalElements());
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("direction", direction);

        return "consultants/list";
    }

    @GetMapping("/consultants/add")
    public String showAddForm(Model model) {
        model.addAttribute("consultant", new ConsultantDTO());
        model.addAttribute("isEdit", false);
        return "consultants/form";
    }

    @PostMapping("/consultants")
    public String addConsultant(@Valid @ModelAttribute("consultant") ConsultantDTO consultantDTO,
                                BindingResult result,
                                Model model) {
        if (result.hasErrors()) {
            model.addAttribute("isEdit", false);
            return "consultants/form";
        }

        try {
            consultantService.createConsultant(consultantDTO);
            return "redirect:/consultants?success=added";
        } catch (IllegalArgumentException e) {
            result.rejectValue("email", "error.duplicate", e.getMessage());
            model.addAttribute("isEdit", false);
            return "consultants/form";
        }
    }

    @GetMapping("/consultants/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        ConsultantDTO consultant = consultantService.getConsultantById(id);
        model.addAttribute("consultant", consultant);
        model.addAttribute("isEdit", true);
        return "consultants/form";
    }

    @PostMapping("/consultants/{id}")
    public String updateConsultant(@PathVariable Long id,
                                   @Valid @ModelAttribute("consultant") ConsultantDTO consultantDTO,
                                   BindingResult result,
                                   Model model) {
        if (result.hasErrors()) {
            model.addAttribute("isEdit", true);
            return "consultants/form";
        }

        try {
            consultantService.updateConsultant(id, consultantDTO);
            return "redirect:/consultants?success=updated";
        } catch (IllegalArgumentException e) {
            result.rejectValue("email", "error.duplicate", e.getMessage());
            model.addAttribute("isEdit", true);
            return "consultants/form";
        }
    }

    @GetMapping("/consultants/delete/{id}")
    public String deleteConsultant(@PathVariable Long id) {
        consultantService.deleteConsultant(id);
        return "redirect:/consultants?success=deleted";
    }

    @GetMapping("/consultants/search")
    public String searchConsultants(
            @RequestParam(required = false) String searchTerm,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "DESC") Sort.Direction direction,
            Model model) {

        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
        Page<ConsultantDTO> consultantsPage = consultantService.searchConsultants(searchTerm, pageable);

        model.addAttribute("consultants", consultantsPage.getContent());
        model.addAttribute("searchTerm", searchTerm);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", consultantsPage.getTotalPages());
        model.addAttribute("totalElements", consultantsPage.getTotalElements());
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("direction", direction);

        return "consultants/search-results";
    }
}
