package com.shutterwave.service;

import com.shutterwave.model.Equipment;
import com.shutterwave.repository.EquipmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EquipmentService {

    @Autowired
    private EquipmentRepository equipmentRepository;

    // Create
    public Equipment createEquipment(Equipment equipment) {
        return equipmentRepository.save(equipment);
    }

    // Read
    public List<Equipment> getAllEquipment() {
        return equipmentRepository.findAll();
    }

    public Optional<Equipment> getEquipmentById(Long id) {
        return equipmentRepository.findById(id);
    }

    // Update (status-only as per your snippet)
    public Equipment updateEquipment(Long id, Equipment updatedEquipment) {
        Optional<Equipment> existing = equipmentRepository.findById(id);
        if (existing.isPresent()) {
            Equipment equipment = existing.get();
            if (updatedEquipment.getStatus() != null) {
                equipment.setStatus(updatedEquipment.getStatus());
            }
            return equipmentRepository.save(equipment);
        }
        return null;
    }

    // Delete
    public void deleteEquipment(Long id) {
        equipmentRepository.deleteById(id);
    }
}
