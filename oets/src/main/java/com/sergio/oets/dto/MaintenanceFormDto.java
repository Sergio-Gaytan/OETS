package com.sergio.oets.dto;

import com.sergio.oets.model.MaintenanceStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class MaintenanceFormDto {

    @NotNull(message = "Equipment is required.")
    private Long equipmentId;

    @NotNull(message = "Maintenance date is required.")
    private LocalDate maintenanceDate;

    @NotBlank(message = "Issue is required.")
    private String issue;

    private String actionTaken;

    @NotBlank(message = "Performed by is required.")
    private String performedBy;

    @NotNull(message = "Status is required.")
    private MaintenanceStatus status;

    public MaintenanceFormDto() {
    }

    public Long getEquipmentId() {
        return equipmentId;
    }

    public void setEquipmentId(Long equipmentId) {
        this.equipmentId = equipmentId;
    }

    public LocalDate getMaintenanceDate() {
        return maintenanceDate;
    }

    public void setMaintenanceDate(LocalDate maintenanceDate) {
        this.maintenanceDate = maintenanceDate;
    }

    public String getIssue() {
        return issue;
    }

    public void setIssue(String issue) {
        this.issue = issue != null ? issue.trim() : null;
    }

    public String getActionTaken() {
        return actionTaken;
    }

    public void setActionTaken(String actionTaken) {
        this.actionTaken = actionTaken != null ? actionTaken.trim() : null;
    }

    public String getPerformedBy() {
        return performedBy;
    }

    public void setPerformedBy(String performedBy) {
        this.performedBy = performedBy != null ? performedBy.trim() : null;
    }

    public MaintenanceStatus getStatus() {
        return status;
    }

    public void setStatus(MaintenanceStatus status) {
        this.status = status;
    }
}