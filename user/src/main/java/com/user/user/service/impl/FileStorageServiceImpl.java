package com.user.user.service.impl;

import com.user.user.service.FileStorageService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import jakarta.annotation.PostConstruct;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class FileStorageServiceImpl implements FileStorageService {

    @Value("${file.upload-dir:uploads}")
    private String uploadDir;

    private Path fileStorageLocation;

    @PostConstruct
    public void init() throws IOException {
        this.fileStorageLocation = Paths.get(uploadDir).toAbsolutePath().normalize();

        // Create upload directory if it doesn't exist
        if (!Files.exists(this.fileStorageLocation)) {
            Files.createDirectories(this.fileStorageLocation);
        }

        // Create subdirectories
        Files.createDirectories(this.fileStorageLocation.resolve("photos"));
        Files.createDirectories(this.fileStorageLocation.resolve("documents"));
    }

    @Override
    public String storeFile(MultipartFile file, String subDirectory) throws IOException {
        // Generate unique filename
        String originalFileName = file.getOriginalFilename();
        String fileExtension = "";
        if (originalFileName != null && originalFileName.contains(".")) {
            fileExtension = originalFileName.substring(originalFileName.lastIndexOf("."));
        }
        String fileName = UUID.randomUUID().toString() + fileExtension;

        // Resolve path
        Path targetLocation = this.fileStorageLocation.resolve(subDirectory).resolve(fileName);

        // Copy file to target location
        Files.copy(file.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);

        // Return relative path
        return subDirectory + "/" + fileName;
    }

    @Override
    public Path getFileStorageLocation() {
        return fileStorageLocation;
    }

    @Override
    public boolean deleteFile(String filePath) {
        try {
            Path fileToDelete = this.fileStorageLocation.resolve(filePath).normalize();
            return Files.deleteIfExists(fileToDelete);
        } catch (IOException e) {
            return false;
        }
    }
}