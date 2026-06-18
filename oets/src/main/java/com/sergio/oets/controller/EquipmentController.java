package com.sergio.oets.controller;

import com.sergio.oets.model.Equipment;
import com.sergio.oets.model.EquipmentStatus;
import com.sergio.oets.service.EquipmentService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/equipment")
public class EquipmentController {
    private final EquipmentService equipmentService;

    public EquipmentController(EquipmentService equipmentService) {
        this.equipmentService = equipmentService;
    }

    @GetMapping
    public String listEquipment(@RequestParam(required = false) String keyword, Model model) {
        model.addAttribute("equipmentList", equipmentService.search(keyword));
        model.addAttribute("keyword", keyword);
        return "equipment/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        Equipment equipment = new Equipment();
        equipment.setStatus(EquipmentStatus.IN_STOCK);
        model.addAttribute("equipment", equipment);
        model.addAttribute("statuses", EquipmentStatus.values());
        return "equipment/form";
    }

    @PostMapping("/save")
    public String saveEquipment(@Valid @ModelAttribute("equipment") Equipment equipment,
                                BindingResult result,
                                Model model) {
        if (result.hasErrors()) {
            model.addAttribute("statuses", EquipmentStatus.values());
            return "equipment/form";
        }

        equipmentService.save(equipment);
        return "redirect:/equipment";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("equipment", equipmentService.findById(id));
        model.addAttribute("statuses", EquipmentStatus.values());
        return "equipment/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteEquipment(@PathVariable Long id) {
        equipmentService.deleteById(id);
        return "redirect:/equipment";
    }
}
