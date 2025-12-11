package com.libraryManagementApp.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@RequiredArgsConstructor
public class UserDto {

    private Long userId;

    @Pattern(
            regexp = "^[A-Z][a-z]+( [a-z]+)*$",
            message = "Name must start with a capital letter and contain only lowercase letters and spaces"
    )
    @Size(min = 4 , message = "name must be have min 4 characters!!!!")
    @NotBlank(message = "user name is required!!!")
    private String userName;

    @Pattern(
            regexp = "^[A-Za-z][A-Za-z0-9._]*@gmail\\.com$",
            message = "Email must start with a letter, can include letters, digits, dots, or underscores, and must end with @gmail.com"
    )
    @NotBlank(message = "email is required filed!!!")
    private String userEmailId;

    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$",
            message = "Password must be at least 8 characters long, contain at least one uppercase letter, one lowercase letter, one digit, and one special character"
    )
    @NotBlank(message = "password is required filed!!!")
    @Size(min = 7 , message = "password filed must be have min 7 characters!!!")
    private String userPassword;

    @Pattern(
            regexp = "^[A-Za-z0-9\\s,./#-]{5,100}$",
            message = "Address must be 5–100 characters long and can contain letters, digits, spaces, commas, periods, hyphens, slashes, or #"
    )
    @NotBlank(message = "address is required filed!!!")
    private String userAddress;

    @Pattern(
            regexp = "^[0-9]{10}$",
            message = "Phone number must contain exactly 10 digits (0–9) without spaces or symbols"
    )
    @Size(min = 10 , message = "phone no must be required min 10 digits!!!")
    @NotBlank(message = "phone no is required filed")
    private String userPhoneNo;

//    private List<BookIssueDto> bookIssueDto = new ArrayList<>();

//    private List<BookDto> book = new ArrayList<>();
}