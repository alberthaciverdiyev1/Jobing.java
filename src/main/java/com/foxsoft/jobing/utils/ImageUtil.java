package com.foxsoft.jobing.utils;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

public class ImageUtil {

    private static final String UPLOAD_DIR = "uploads/";
    public static String saveImage(MultipartFile file, String subFolder) {
        if (file == null || file.isEmpty()) {
            return null;
        }

        try {
            Path folderPath = Paths.get(UPLOAD_DIR + subFolder);
            Files.createDirectories(folderPath);

            String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
            Path filePath = folderPath.resolve(fileName);

            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            return "/" + UPLOAD_DIR + subFolder + "/" + fileName;

        } catch (IOException e) {
            throw new RuntimeException("Failed to save image", e);
        }
    }
    public static void deleteImage(String imageUrl) {
        if (imageUrl == null) return;

        try {
            Path path = Paths.get(imageUrl.replaceFirst("^/", ""));
            Files.deleteIfExists(path);
        } catch (IOException e) {
            throw new RuntimeException("Failed to delete image", e);
        }
    }
}
