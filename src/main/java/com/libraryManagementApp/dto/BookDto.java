package com.libraryManagementApp.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Data
@RequiredArgsConstructor
public class BookDto {

    private Long bookId;

    @Pattern(regexp = "^[a-zA-Z\\s]+$" ,
    message = "Book name must contain only letters and single spaces, no digits or symbols")
    @NotBlank(message = "book name is required filed!!!")
    @Size(min = 6 , message = "book name must be have min 6 characters!!!")
    private String bookName;

    private String bookImages;

    @Pattern(regexp = "^(?!-)(\\\\d+)(\\\\.\\\\d{1,2})?$",message = "invalid book format!!!")
    @Positive(message = "Book price must be positive")
    @Digits(integer = 10, fraction = 2, message = "Price must be valid with up to 2 decimals")
    @NotBlank(message = "book price is required!!!")
    private Double bookPrice;

    private UserDto user;

    private AuthorDto author;

    private CategoryDto category;

    private List<BookCopiesDto> bookCopiesDtoList = new ArrayList<>();

//    private List<BookIssueDto> bookIssueDto = new ArrayList<>();
}