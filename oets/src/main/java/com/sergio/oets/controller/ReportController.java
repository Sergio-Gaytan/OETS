package com.sergio.oets.controller;

import com.sergio.oets.service.ReportService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ReportController {
    private final ReportService reportService;
    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }
    @GetMapping("/reports/equipment-status")
    public String equipmentStatusReport(Model model) {
        model.addAllAttributes(reportService.generateReport());
        return "reports/equipment-status";
    }
}
