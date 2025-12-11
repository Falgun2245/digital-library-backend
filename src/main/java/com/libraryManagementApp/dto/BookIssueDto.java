package com.libraryManagementApp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class BookIssueDto {

    private Long id;

    @Pattern(regexp = "^[A-Za-z ]+$")
    @NotBlank(message = "book issue name is required!!!")
    @Size(min = 5 , message = "book issue name is required!!!")
    private String bookIssueName;

    @Pattern(regexp = "^[A-Za-z ]+$")
    @NotBlank(message = "book status is required!!!")
    @Size(min = 5 , message = "book issue status is required!!!")
    private String bookIssueStatus;


    private UserDto user;

    private BookDto book;

    public BookIssueDto() {

        System.out.println("I am From Book Issue Dto...");
    }

    public BookIssueDto(Long id , String bookIssueStatus , String bookIssueName , UserDto user , BookDto book) {

        this.id = id;
        this.bookIssueStatus = bookIssueStatus;
        this.bookIssueName = bookIssueName;
        this.user = user;
        this.book = book;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBookIssueStatus() {
        return bookIssueStatus;
    }

    public void setBookIssueStatus(String bookIssueStatus) {
        this.bookIssueStatus = bookIssueStatus;
    }

    public String getBookIssueName() {
        return bookIssueName;
    }

    public void setBookIssueName(String bookIssueName) {
        this.bookIssueName = bookIssueName;
    }

    public UserDto getUser() {
        return user;
    }

    public void setUser(UserDto user) {
        this.user = user;
    }

    public BookDto getBook() {
        return book;
    }

    public void setBook(BookDto book) {
        this.book = book;
    }
}