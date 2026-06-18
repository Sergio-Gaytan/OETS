package com.sergio.oets.repository;

import com.sergio.oets.model.Assignment;
import com.sergio.oets.model.Equipment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AssignmentRepository extends JpaRepository<Assignment, Long> {
    List<Assignment> findByReturnedDateIsNull();
    Optional<Assignment> findByEquipmentAndReturnedDateIsNull(Equipment equipment);
    List<Assignment> findByUserId(Long userId);
}
