package com.sergio.oets.controller;

import com.sergio.oets.dto.MaintenanceFormDto;
import com.sergio.oets.model.Equipment;
import com.sergio.oets.model.MaintenanceLog;
import com.sergio.oets.model.MaintenanceStatus;
import com.sergio.oets.repository.EquipmentRepository;
import com.sergio.oets.service.MaintenanceService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/maintenance")
public class MaintenanceController {

    private final MaintenanceService maintenanceService;
    private final EquipmentRepository equipmentRepository;

    public MaintenanceController(MaintenanceService maintenanceService,
                                 EquipmentRepository equipmentRepository) {
        this.maintenanceService = maintenanceService;
        this.equipmentRepository = equipmentRepository;
    }

    @GetMapping
    public String listMaintenance(Model model) {
        model.addAttribute("maintenanceLogs", maintenanceService.findAll());
        return "maintenance/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        MaintenanceFormDto maintenanceForm = new MaintenanceFormDto();
        maintenanceForm.setMaintenanceDate(LocalDate.now());
        maintenanceForm.setStatus(MaintenanceStatus.OPEN);

        model.addAttribute("maintenanceForm", maintenanceForm);
        model.addAttribute("equipmentList", equipmentRepository.findAll());
        model.addAttribute("statuses", MaintenanceStatus.values());

        return "maintenance/form";
    }

    @PostMapping("/save")
    public String saveMaintenance(@Valid @ModelAttribute("maintenanceForm") MaintenanceFormDto maintenanceForm,
                                  BindingResult result,
                                  Model model) {
        if (result.hasErrors()) {
            model.addAttribute("equipmentList", equipmentRepository.findAll());
            model.addAttribute("statuses", MaintenanceStatus.values());
            return "maintenance/form";
        }

        Equipment equipment = equipmentRepository.findById(maintenanceForm.getEquipmentId())
                .orElseThrow(() -> new IllegalArgumentException("Equipment not found."));

        MaintenanceLog maintenanceLog = new MaintenanceLog();
        maintenanceLog.setEquipment(equipment);
        maintenanceLog.setMaintenanceDate(maintenanceForm.getMaintenanceDate());
        maintenanceLog.setIssue(maintenanceForm.getIssue());
        maintenanceLog.setActionTaken(maintenanceForm.getActionTaken());
        maintenanceLog.setPerformedBy(maintenanceForm.getPerformedBy());
        maintenanceLog.setStatus(maintenanceForm.getStatus());

        try {
            maintenanceService.save(maintenanceLog);
        } catch (IllegalArgumentException ex) {
            model.addAttribute("equipmentList", equipmentRepository.findAll());
            model.addAttribute("statuses", MaintenanceStatus.values());
            model.addAttribute("errorMessage", ex.getMessage());
            return "maintenance/form";
        }

        return "redirect:/maintenance";
    }
}