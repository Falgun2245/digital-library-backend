package com.libraryManagementApp.response;

public class ExceptionResponse {

    public String message;
    public boolean isFound;

    public ExceptionResponse(String message , boolean isFound) {

        this.message = message;
        this.isFound = isFound;
    }
}