package com.sergio.oets.service;

import com.sergio.oets.model.MaintenanceLog;

import java.util.List;

public interface MaintenanceService {
    List<MaintenanceLog> findAll();
    List<MaintenanceLog> findByEquipmentId(Long equipmentId);
    MaintenanceLog findById(Long id);
    MaintenanceLog save(MaintenanceLog maintenanceLog);
}
