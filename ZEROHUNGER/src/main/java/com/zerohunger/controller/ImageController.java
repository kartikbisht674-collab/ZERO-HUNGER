package com.zerohunger.controller;

import com.zerohunger.service.FileStorageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class ImageController {

    private final FileStorageService fileStorageService;

    public ImageController(FileStorageService fileStorageService) {
        this.fileStorageService = fileStorageService;
    }

    @PostMapping("/upload-image")
    public ResponseEntity<Map<String, String>> uploadImage(@RequestParam MultipartFile file) {
        String imageUrl = fileStorageService.storeImage(file);
        return ResponseEntity.ok(Map.of("imageUrl", imageUrl));
    }
}
