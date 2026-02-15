package com.example.laptopshop.service;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class UploadService {

    public String saveUpLoadFile(MultipartFile file, String targetFolder) {

        if (file.isEmpty()) {
            return "";
        }

        Path rootLocation = Paths.get("src/main/webapp/resources/images/" + targetFolder);

        try {

            if (!Files.exists(rootLocation)) {
                Files.createDirectories(rootLocation);
            }

            String finalName = UUID.randomUUID().toString() + "-" + file.getOriginalFilename();

            /*
             * xac dinh vi tri file luu:
             * resolve: noi vao duong link phan rootLocation
             * lay ten file ma user upload -> bo cac ky tu thua
             * -> chuyen thanh duong dan day du tu o dia
             */
            Path destinationFile = rootLocation.resolve(
                    Paths.get(finalName))
                    .normalize().toAbsolutePath();

            // save file
            try (InputStream inputStream = file.getInputStream()) {
                Files.copy(inputStream, destinationFile,
                        StandardCopyOption.REPLACE_EXISTING);
            }
            return finalName;
        } catch (IOException e) {
            e.printStackTrace();
            return "";
        }
    }

}
