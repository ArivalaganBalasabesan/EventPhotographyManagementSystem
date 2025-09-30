package com.shutterwave.controller;

import com.shutterwave.model.Photo;
import com.shutterwave.service.PhotoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.MediaType;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

@RestController
@RequestMapping("/api/photos")
@CrossOrigin(origins = "*")
public class PhotoController {

    @Autowired
    private PhotoService photoService;

    @Value("${app.upload.dir:uploads}")
    private String uploadDir;

    // Create
    @PostMapping
    public Photo createPhoto(@RequestBody Photo photo) {
        return photoService.createPhoto(photo);
    }

    // Read all
    @GetMapping
    public List<Photo> getAllPhotos() {
        return photoService.getAllPhotos();
    }

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePhoto(@PathVariable Long id) {
        photoService.deletePhoto(id);
        return ResponseEntity.ok().build();
    }

    // PRD: Photo upload (stub handling)
    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<List<Photo>> uploadPhotos(@RequestPart("files") List<MultipartFile> files,
                                                    @RequestPart(value = "metadata", required = false) String metadataJson,
                                                    @RequestPart(value = "shootId", required = false) Long shootId) {
        try {
            Files.createDirectories(Path.of(uploadDir));
            List<Photo> saved = new ArrayList<>();
            for (MultipartFile f : files) {
                String safeName = System.currentTimeMillis() + "_" + f.getOriginalFilename();
                Path target = Path.of(uploadDir, safeName);
                Files.copy(f.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);
                Photo p = new Photo();
                if (shootId != null) p.setShootId(shootId);
                p.setFileName(safeName);
                p.setMetadata(metadataJson);
                saved.add(photoService.createPhoto(p));
            }
            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    // PRD: Photo metadata (stub processing)
    @PostMapping("/metadata")
    public ResponseEntity<List<Photo>> addMetadata(@RequestBody List<Photo> photosWithMetadata) {
        List<Photo> updated = photoService.updateMetadataBatch(photosWithMetadata);
        return ResponseEntity.ok(updated);
    }
}
