package com.libraryManagementApp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;

@Data
@AllArgsConstructor
public class BookCopiesDto {

    private Long copiesId;

    @Value("${status}")
    private String copyStatus;

    private String barCode;

    private BookDto book;
}