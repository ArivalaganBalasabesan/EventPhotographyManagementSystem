package com.shutterwave.controller;

import com.shutterwave.model.Shoot;
import com.shutterwave.service.ShootService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/shoots")
@CrossOrigin(origins = "*")
public class ShootController {

    @Autowired
    private ShootService shootService;

    // Create
    @PostMapping
    public Shoot createShoot(@RequestBody Shoot shoot) {
        return shootService.createShoot(shoot);
    }

    // Read all
    @GetMapping
    public List<Shoot> getAllShoots() {
        return shootService.getAllShoots();
    }

    // Read one
    @GetMapping("/{id}")
    public ResponseEntity<Shoot> getShootById(@PathVariable Long id) {
        Optional<Shoot> shoot = shootService.getShootById(id);
        return shoot.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Update
    @PutMapping("/{id}")
    public ResponseEntity<Shoot> updateShoot(@PathVariable Long id, @RequestBody Shoot shoot) {
        Shoot updated = shootService.updateShoot(id, shoot);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteShoot(@PathVariable Long id) {
        shootService.deleteShoot(id);
        return ResponseEntity.ok().build();
    }

    // PRD: Photographer assignments view
    @GetMapping("/photographers/{id}/assignments")
    public List<Shoot> getAssignmentsForPhotographer(@PathVariable("id") Long photographerId) {
        return shootService.getAllShoots().stream()
                .filter(s -> s.getPhotographerId() != null && s.getPhotographerId().equals(photographerId))
                .toList();
    }
}
