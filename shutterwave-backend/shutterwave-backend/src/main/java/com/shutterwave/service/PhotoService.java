package com.shutterwave.service;

import com.shutterwave.model.Photo;
import com.shutterwave.repository.PhotoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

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
}
