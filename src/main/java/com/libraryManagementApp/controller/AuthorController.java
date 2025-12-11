package com.libraryManagementApp.controller;

import com.libraryManagementApp.dto.AuthorDto;
import com.libraryManagementApp.service.AuthorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/v6/author")
public class AuthorController {

    @Autowired
    private AuthorService authorService;

    @Value("${authorImage.path}")
    private String filePath;

    @PostMapping("/add/admin/author/category/{categoryId}")
    public ResponseEntity<AuthorDto> addAuthor(@Valid @RequestParam(value = "authorName") String authorName,
                                               @RequestParam(value = "authorImage")MultipartFile multipartFile,
                                               @PathVariable("categoryId") Long categoryId) throws IOException {

        AuthorDto author = new AuthorDto();
        author.setAuthorName(authorName);

        return ResponseEntity.status(HttpStatus.CREATED).body(authorService.addAuthor(author,filePath,multipartFile,categoryId));
    }

    @GetMapping("/getAll/public/author")
    public ResponseEntity<List<AuthorDto>> getAllAuthor() {

        return new ResponseEntity<List<AuthorDto>>(authorService.getAllAuthor(),HttpStatus.OK);
    }

    @GetMapping("/admin/get/author/{Id}")
    public ResponseEntity<AuthorDto> getAuthorById(@PathVariable("Id") Long authorId) {

        return ResponseEntity.status(HttpStatus.OK).body(authorService.getAuthorById(authorId));
    }

    @PutMapping("/admin/modify/author/{Id}")
    public ResponseEntity<AuthorDto> updateAuthorById(@PathVariable("Id") Long authorId,@Valid @RequestBody AuthorDto authorDto) {

        return new ResponseEntity<AuthorDto>(authorService.updateAuthorById(authorId,authorDto),HttpStatus.OK);
    }

    @GetMapping("/admin/get/author/details/by/category")
    public ResponseEntity<List<AuthorDto>> getAllAuthorsByCategoryName(@RequestParam(value = "CategoryName") String categoryName) {

        return ResponseEntity.status(HttpStatus.OK).body(authorService.getAllAuthorsByCategoryName(categoryName));
    }
}