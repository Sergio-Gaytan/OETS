package com.sergio.oets.service;

import com.sergio.oets.model.Assignment;

import java.util.List;

public interface AssignmentService {
    List<Assignment> findAll();
    List<Assignment> findActiveAssignments();
    Assignment findById(Long id);
    Assignment save(Assignment assignment);
    void markReturned(Long assignmentId);
}
