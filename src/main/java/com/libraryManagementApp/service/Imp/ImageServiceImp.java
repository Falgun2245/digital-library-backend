package com.libraryManagementApp.service.Imp;

import com.libraryManagementApp.customException.DirectoryNotFoundException;
import com.libraryManagementApp.service.ImageService;
import jakarta.mail.FolderNotFoundException;
import org.apache.commons.io.FilenameUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class ImageServiceImp implements ImageService {


    @Override
    public String userImage(String path, MultipartFile multipartFile) throws IOException {


        if(multipartFile.isEmpty()) {

            throw new RuntimeException("this File is empty!!!");
        }

        File userImage = new File(path);

        if(!userImage.exists()) {

            boolean createdImage = userImage.mkdirs();

            if(!createdImage) {

                throw new RuntimeException("file is not created!!!");
            }
        }

        String fileName = multipartFile.getOriginalFilename();

        String extension = FilenameUtils.getExtension(fileName);

        if(!extension.equals("jpg") && !extension.equals("png")) {

            throw new IllegalArgumentException("file format allowed only jpg & png");
        }

        if(multipartFile.getSize() > 2 * 1024 * 1024) {

            throw new IllegalArgumentException("file size is more than 2MB!!!");
        }

        String newName = UUID.randomUUID().toString() + extension;

        Path FileFullPath = Paths.get(path + File.separator + newName);

        Files.copy(multipartFile.getInputStream() , FileFullPath);

        return newName;
    }


    @Override
    public String bookImages(String path, MultipartFile[] multipartFiles) throws IOException {

        if (path == null || path.trim().isEmpty()) {
            throw new RuntimeException("Image upload path is NULL! Check application.properties");
        }

        File uploadFolder = new File(path);

        if (!uploadFolder.exists()) {
            boolean created = uploadFolder.mkdirs();

            if (!created) {
                throw new RuntimeException("Failed to create upload directory: " + path);
            }
        }

        List<String> fileList = new ArrayList<>();

        for (MultipartFile file : multipartFiles) {

            if (file.isEmpty()) {
                throw new RuntimeException("File is Empty!");
            }

            String fileName = file.getOriginalFilename();

            Path fullPath = Paths.get(path, fileName);

            Files.copy(file.getInputStream(), fullPath, StandardCopyOption.REPLACE_EXISTING);

            fileList.add(fileName);
        }

        return String.join(",", fileList);
    }

    public String authorImage(String path , MultipartFile multipartFile) throws IOException {

        if(multipartFile.isEmpty()) {

            throw new RuntimeException("File is empty!!");
        }

        File directory = new File(path);

        if(!directory.exists()) {

            boolean iscreated = directory.mkdirs();

            if(!iscreated) {

                throw new DirectoryNotFoundException("directory is not found!!!");
            }
        }

        String oldFileName = multipartFile.getOriginalFilename();
        String extension = FilenameUtils.getExtension(oldFileName);

        if(!extension.equals("jpg") && !extension.equals("png")) {

            throw new IllegalArgumentException("file support only .jpg/.png");
        }

        String fileName = UUID.randomUUID().toString() + extension;
        Path fullPath = Paths.get(path,File.separator,fileName);
        Files.copy(multipartFile.getInputStream(),fullPath);

        return String.join(",",fileName);
    }
}