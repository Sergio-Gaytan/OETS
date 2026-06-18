package com.sergio.oets.repository;

import com.sergio.oets.model.Equipment;
import com.sergio.oets.model.EquipmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EquipmentRepository extends JpaRepository<Equipment, Long> {
    Optional<Equipment> findByAssetTag(String assetTag);
    boolean existsByAssetTag(String assetTag);
    boolean existsBySerialNumber(String serialNumber);
    List<Equipment> findByAssetTagContainingIgnoreCaseOrTypeContainingIgnoreCaseOrLocationContainingIgnoreCase(String assetTag, String type, String location);
    List<Equipment> findByStatus(EquipmentStatus status);

}
