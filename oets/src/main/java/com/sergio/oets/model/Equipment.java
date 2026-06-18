package com.sergio.oets.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
@Entity
@Table(name = "equipment")

public class Equipment extends BaseEntity {
    @NotBlank(message = "Asset tag is required.")
    @Column(nullable = false, unique = true)
    private String assetTag;

    @NotBlank(message ="Serial number is required.")
    @Column(nullable = false, unique = true)
    private String serialNumber;

    @NotBlank(message = "Equipment type is required.")
    @Column(nullable = false)
    private String type;

    @NotBlank(message = "Model is required.")
    @Column(nullable = false)
    private String model;

    @NotBlank(message = "Location is required.")
    @Column(nullable = false)
    private String location;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EquipmentStatus status;

    public Equipment() {
        this.status = EquipmentStatus.IN_STOCK;
    }
    public String getAssetTag() {
        return assetTag;
    }
    public void setAssetTag(String assetTag) {
        this.assetTag = assetTag != null ? assetTag.trim().toUpperCase() : null;
    }
    public String getSerialNumber() {
        return serialNumber;
    }
    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber != null ? serialNumber.trim() : null;
    }
    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type != null ? type.trim() : null;
    }
    public String getModel() {
        return model;
    }
    public void setModel(String model) {
        this.model = model != null ? model.trim() : null;
    }
    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location != null ? location.trim() : null;
    }
    public EquipmentStatus getStatus() {
        return status;
    }
    public void setStatus(EquipmentStatus status) {
        this.status = status;
    }

}
