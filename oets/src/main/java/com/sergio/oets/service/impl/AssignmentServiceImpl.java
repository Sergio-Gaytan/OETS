package com.sergio.oets.service.impl;

import com.sergio.oets.model.Assignment;
import com.sergio.oets.model.Equipment;
import com.sergio.oets.model.EquipmentStatus;
import com.sergio.oets.repository.AssignmentRepository;
import com.sergio.oets.repository.EquipmentRepository;
import com.sergio.oets.service.AssignmentService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AssignmentServiceImpl implements AssignmentService {

    private final AssignmentRepository assignmentRepository;
    private final EquipmentRepository equipmentRepository;

    public AssignmentServiceImpl(AssignmentRepository assignmentRepository,
                                 EquipmentRepository equipmentRepository) {
        this.assignmentRepository = assignmentRepository;
        this.equipmentRepository = equipmentRepository;
    }

    @Override
    public List<Assignment> findAll() {
        return assignmentRepository.findAll();
    }

    @Override
    public List<Assignment> findActiveAssignments() {
        return assignmentRepository.findByReturnedDateIsNull();
    }

    @Override
    public Assignment findById(Long id) {
        return assignmentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Assignment not found."));
    }

    @Override
    public Assignment save(Assignment assignment) {
        Equipment equipment = assignment.getEquipment();

        if (equipment == null || equipment.getId() == null) {
            throw new IllegalArgumentException("Equipment is required.");
        }

        Equipment managedEquipment = equipmentRepository.findById(equipment.getId())
                .orElseThrow(() -> new IllegalArgumentException("Equipment not found."));

        if (assignment.getAssignedDate() == null) {
            assignment.setAssignedDate(LocalDateTime.now());
        }

        if (assignment.getDueDate() != null &&
                assignment.getDueDate().isBefore(assignment.getAssignedDate())) {
            throw new IllegalArgumentException("Due date cannot be before assigned date.");
        }

        assignmentRepository.findByEquipmentAndReturnedDateIsNull(managedEquipment)
                .ifPresent(existing -> {
                    throw new IllegalArgumentException("This equipment is already assigned.");
                });

        managedEquipment.setStatus(EquipmentStatus.ASSIGNED);
        equipmentRepository.save(managedEquipment);

        assignment.setEquipment(managedEquipment);
        return assignmentRepository.save(assignment);
    }

    @Override
    public void markReturned(Long assignmentId) {
        Assignment assignment = findById(assignmentId);

        if (assignment.getReturnedDate() == null) {
            assignment.setReturnedDate(LocalDateTime.now());

            Equipment equipment = assignment.getEquipment();
            equipment.setStatus(EquipmentStatus.IN_STOCK);

            equipmentRepository.save(equipment);
            assignmentRepository.save(assignment);
        }
    }
}