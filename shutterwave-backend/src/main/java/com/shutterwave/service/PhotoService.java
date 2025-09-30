package com.shutterwave.service;

import com.shutterwave.model.Photo;
import com.shutterwave.repository.PhotoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.ArrayList;

@Service
public class PhotoService {

    @Autowired
    private PhotoRepository photoRepository;

    // Create
    public Photo createPhoto(Photo photo) {
        return photoRepository.save(photo);
    }

    // Read
    public List<Photo> getAllPhotos() {
        return photoRepository.findAll();
    }

    // Delete
    public void deletePhoto(Long id) {
        photoRepository.deleteById(id);
    }

    public List<Photo> updateMetadataBatch(List<Photo> photos) {
        if (photos == null || photos.isEmpty()) return List.of();
        List<Photo> updated = new ArrayList<>();
        for (Photo p : photos) {
            if (p.getId() == null) continue;
            photoRepository.findById(p.getId()).ifPresent(existing -> {
                existing.setMetadata(p.getMetadata());
                updated.add(photoRepository.save(existing));
            });
        }
        return updated;
    }
}
