package com.sergio.oets.service.impl;

import com.sergio.oets.model.Equipment;
import com.sergio.oets.repository.EquipmentRepository;
import com.sergio.oets.service.EquipmentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipmentServiceImpl implements EquipmentService {
    private final EquipmentRepository equipmentRepository;

    public EquipmentServiceImpl(EquipmentRepository equipmentRepository) {
        this.equipmentRepository = equipmentRepository;
    }

    @Override
    public List<Equipment> findAll() {
        return equipmentRepository.findAll();
    }

    @Override
    public List<Equipment> search(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return equipmentRepository.findAll();
        }

        String clean = keyword.trim();
        return equipmentRepository
                .findByAssetTagContainingIgnoreCaseOrTypeContainingIgnoreCaseOrLocationContainingIgnoreCase(
                        clean, clean, clean
                );
    }

    @Override
    public Equipment findById(Long id) {
        return equipmentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Equipment not found."));
    }

    @Override
    public Equipment save(Equipment equipment) {
        return equipmentRepository.save(equipment);
    }

    @Override
    public void deleteById(Long id) {
        equipmentRepository.deleteById(id);
    }
}
