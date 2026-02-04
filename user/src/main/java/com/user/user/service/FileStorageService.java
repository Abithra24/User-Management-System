package com.user.user.service;

import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.Path;

public interface FileStorageService {
    String storeFile(MultipartFile file, String subDirectory) throws IOException;
    Path getFileStorageLocation();
    void init() throws IOException;
    boolean deleteFile(String filePath);
}