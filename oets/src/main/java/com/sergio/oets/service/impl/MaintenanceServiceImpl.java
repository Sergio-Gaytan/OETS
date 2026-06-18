package com.sergio.oets.service.impl;

import com.sergio.oets.model.Equipment;
import com.sergio.oets.model.EquipmentStatus;
import com.sergio.oets.model.MaintenanceLog;
import com.sergio.oets.model.MaintenanceStatus;
import com.sergio.oets.repository.EquipmentRepository;
import com.sergio.oets.repository.MaintenanceLogRepository;
import com.sergio.oets.service.MaintenanceService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MaintenanceServiceImpl implements MaintenanceService {

    private final MaintenanceLogRepository maintenanceLogRepository;
    private final EquipmentRepository equipmentRepository;

    public MaintenanceServiceImpl(MaintenanceLogRepository maintenanceLogRepository,
                                  EquipmentRepository equipmentRepository) {
        this.maintenanceLogRepository = maintenanceLogRepository;
        this.equipmentRepository = equipmentRepository;
    }

    @Override
    public List<MaintenanceLog> findAll() {
        return maintenanceLogRepository.findAll();
    }

    @Override
    public List<MaintenanceLog> findByEquipmentId(Long equipmentId) {
        return maintenanceLogRepository.findByEquipmentId(equipmentId);
    }

    @Override
    public MaintenanceLog findById(Long id) {
        return maintenanceLogRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Maintenance record not found."));
    }

    @Override
    public MaintenanceLog save(MaintenanceLog maintenanceLog) {
        if (maintenanceLog.getEquipment() == null || maintenanceLog.getEquipment().getId() == null) {
            throw new IllegalArgumentException("Equipment is required.");
        }

        Equipment equipment = equipmentRepository.findById(maintenanceLog.getEquipment().getId())
                .orElseThrow(() -> new IllegalArgumentException("Equipment not found."));

        if (maintenanceLog.getStatus() == MaintenanceStatus.OPEN) {
            equipment.setStatus(EquipmentStatus.IN_REPAIR);
        } else if (maintenanceLog.getStatus() == MaintenanceStatus.CLOSED &&
                equipment.getStatus() == EquipmentStatus.IN_REPAIR) {
            equipment.setStatus(EquipmentStatus.IN_STOCK);
        }

        equipmentRepository.save(equipment);
        maintenanceLog.setEquipment(equipment);

        return maintenanceLogRepository.save(maintenanceLog);
    }
}