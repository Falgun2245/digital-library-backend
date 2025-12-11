package com.libraryManagementApp.customException;

public class NameNotFoundException extends RuntimeException {

    private String message;

    public NameNotFoundException(String message) {

        super(String.format("%s" , message));
        this.message = message;
    }
}