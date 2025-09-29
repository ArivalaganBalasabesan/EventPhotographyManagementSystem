package com.shutterwave.service;

import com.shutterwave.model.Shoot;
import com.shutterwave.repository.ShootRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ShootService {

    @Autowired
    private ShootRepository shootRepository;

    // Create
    public Shoot createShoot(Shoot shoot) {
        return shootRepository.save(shoot);
    }

    // Read
    public List<Shoot> getAllShoots() {
        return shootRepository.findAll();
    }

    public Optional<Shoot> getShootById(Long id) {
        return shootRepository.findById(id);
    }

    // Update (status-only as per your snippet)
    public Shoot updateShoot(Long id, Shoot updatedShoot) {
        Optional<Shoot> existing = shootRepository.findById(id);
        if (existing.isPresent()) {
            Shoot shoot = existing.get();
            if (updatedShoot.getStatus() != null) {
                shoot.setStatus(updatedShoot.getStatus());
            }
            return shootRepository.save(shoot);
        }
        return null;
    }

    // Delete
    public void deleteShoot(Long id) {
        shootRepository.deleteById(id);
    }
}
