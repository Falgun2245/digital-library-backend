package com.libraryManagementApp.customException;


public class DirectoryNotFoundException extends RuntimeException{

    private String message;

    public DirectoryNotFoundException(String message) {

        super(String.format("%s",message));
        this.message = message;
    }
}