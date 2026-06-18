package com.sergio.oets.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class AssignmentFormDto {

    @NotNull(message = "Equipment is required.")
    private Long equipmentId;

    @NotNull(message = "User is required.")
    private Long userId;

    @NotNull(message = "Assigned date is required.")
    private LocalDate assignedDate;

    private LocalDate dueDate;

    private String notes;

    public AssignmentFormDto() {
    }

    public Long getEquipmentId() {
        return equipmentId;
    }

    public void setEquipmentId(Long equipmentId) {
        this.equipmentId = equipmentId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public LocalDate getAssignedDate() {
        return assignedDate;
    }

    public void setAssignedDate(LocalDate assignedDate) {
        this.assignedDate = assignedDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes != null ? notes.trim() : null;
    }
}