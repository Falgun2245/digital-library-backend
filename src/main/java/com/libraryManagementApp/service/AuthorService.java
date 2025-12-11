package com.libraryManagementApp.service;

import com.libraryManagementApp.dto.AuthorDto;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface AuthorService {

    AuthorDto addAuthor(AuthorDto authorDto, String filePath, MultipartFile multipartFile,Long categoryId) throws IOException;

    List<AuthorDto> getAllAuthor();

    AuthorDto getAuthorById(Long authorId);

    AuthorDto updateAuthorById(Long authorId,AuthorDto authorDto);

    List<AuthorDto> getAllAuthorsByCategoryName(String categoryName);
}