package com.libraryManagementApp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class TransectionDto {

    // Transection Dto is Remaining I modified only transaction Entity.
    private Long id;

    @NotBlank(message = "transection type is required!!!")
    @Pattern(regexp = "ISSUE|RETURN|RENEW|PURCHASE|FINE" ,
            message = "You have to must choose at least one option to payment --> ISSUE|RETURN|RENEW|PURCHASE|FINE")
    private String transectionType;

    @NotBlank(message = "transection amount is required!")
    @Pattern(regexp = "^[1-9][0-9]*$" , message = "you have to enter At least 10 Rupes!")
    private String transectionAmount;

    private UserDto user;

    private BookDto book;
}