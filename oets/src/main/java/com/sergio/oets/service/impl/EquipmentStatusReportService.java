package com.sergio.oets.service.impl;

import com.sergio.oets.model.Equipment;
import com.sergio.oets.repository.EquipmentRepository;
import com.sergio.oets.service.ReportService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;


@Service
public class EquipmentStatusReportService implements ReportService {
    private final EquipmentRepository equipmentRepository;

    public EquipmentStatusReportService(EquipmentRepository equipmentRepository) {
        this.equipmentRepository = equipmentRepository;
    }
    @Override
    public Map<String, Object> generateReport() {
        Map<String, Object> reportData = new HashMap<>();
        reportData.put("title", "Equipment Status Report");
        reportData.put("generatedAt", LocalDateTime.now());
        reportData.put("rows", equipmentRepository.findAll());
        return reportData;
    }
}
