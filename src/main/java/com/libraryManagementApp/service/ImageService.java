package com.libraryManagementApp.service;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface ImageService {

    public String userImage(String path , MultipartFile multipartFile) throws IOException;

    public String bookImages(String path , MultipartFile[] multipartFiles) throws IOException;

    String authorImage(String path, MultipartFile multipartFile) throws IOException;
}