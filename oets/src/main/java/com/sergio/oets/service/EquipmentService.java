package com.sergio.oets.service;

import com.sergio.oets.model.Equipment;

import java.util.List;

public interface EquipmentService {
    List<Equipment> findAll();
    List<Equipment> search(String keyword);
    Equipment findById(Long id);
    Equipment save(Equipment equipment);
    void deleteById(Long id);
}
