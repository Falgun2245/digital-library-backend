package com.libraryManagementApp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class CategoryDto {

    private Long CategoryId;

    @NotBlank(message = "category name is required!!!")
    @Pattern(regexp = "^[A-Za-z][A-Za-z ]{2,39}$",message = "category name allows only lower,upper characters between 2 to 39")
    private String categoryName;
}