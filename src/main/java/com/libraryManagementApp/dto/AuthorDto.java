package com.libraryManagementApp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class AuthorDto {

    private Long authorId;

    @NotBlank
    @Pattern(regexp = "^[A-Za-z][A-Za-z .-]{1,49}$",message = "Author name must contain only letters, spaces, dots, or hyphens and must be 2–50 characters long")
    private String authorName;

    private String authorImage;

    private CategoryDto category;
}