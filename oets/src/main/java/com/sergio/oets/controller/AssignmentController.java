package com.sergio.oets.controller;

import com.sergio.oets.dto.AssignmentFormDto;
import com.sergio.oets.model.Assignment;
import com.sergio.oets.model.Equipment;
import com.sergio.oets.model.User;
import com.sergio.oets.repository.EquipmentRepository;
import com.sergio.oets.repository.UserRepository;
import com.sergio.oets.service.AssignmentService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/assignments")
public class AssignmentController {

    private final AssignmentService assignmentService;
    private final EquipmentRepository equipmentRepository;
    private final UserRepository userRepository;

    public AssignmentController(AssignmentService assignmentService,
                                EquipmentRepository equipmentRepository,
                                UserRepository userRepository) {
        this.assignmentService = assignmentService;
        this.equipmentRepository = equipmentRepository;
        this.userRepository = userRepository;
    }

    @GetMapping
    public String listAssignments(Model model) {
        model.addAttribute("assignments", assignmentService.findAll());
        return "assignments/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        AssignmentFormDto assignmentForm = new AssignmentFormDto();
        assignmentForm.setAssignedDate(LocalDate.now());

        List<Equipment> equipmentList = equipmentRepository.findAll();
        List<User> users = userRepository.findAll();

        model.addAttribute("assignmentForm", assignmentForm);
        model.addAttribute("equipmentList", equipmentList);
        model.addAttribute("users", users);

        return "assignments/form";
    }

    @PostMapping("/save")
    public String saveAssignment(@Valid @ModelAttribute("assignmentForm") AssignmentFormDto assignmentForm,
                                 BindingResult result,
                                 Model model) {
        List<Equipment> equipmentList = equipmentRepository.findAll();
        List<User> users = userRepository.findAll();

        if (result.hasErrors()) {
            model.addAttribute("equipmentList", equipmentList);
            model.addAttribute("users", users);
            return "assignments/form";
        }

        Equipment equipment = equipmentRepository.findById(assignmentForm.getEquipmentId())
                .orElseThrow(() -> new IllegalArgumentException("Equipment not found."));

        User user = userRepository.findById(assignmentForm.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("User not found."));

        Assignment assignment = new Assignment();
        assignment.setEquipment(equipment);
        assignment.setUser(user);
        assignment.setAssignedDate(assignmentForm.getAssignedDate().atStartOfDay());

        if (assignmentForm.getDueDate() != null) {
            assignment.setDueDate(assignmentForm.getDueDate().atStartOfDay());
        }

        assignment.setNotes(assignmentForm.getNotes());

        try {
            assignmentService.save(assignment);
        } catch (IllegalArgumentException ex) {
            model.addAttribute("equipmentList", equipmentList);
            model.addAttribute("users", users);
            model.addAttribute("errorMessage", ex.getMessage());
            return "assignments/form";
        }

        return "redirect:/assignments";
    }

    @GetMapping("/return/{id}")
    public String markReturned(@PathVariable Long id) {
        assignmentService.markReturned(id);
        return "redirect:/assignments";
    }
}