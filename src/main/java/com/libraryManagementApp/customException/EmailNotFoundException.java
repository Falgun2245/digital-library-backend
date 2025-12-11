package com.libraryManagementApp.customException;

public class EmailNotFoundException extends RuntimeException {

    private String resource;
    private String message;

    public EmailNotFoundException(String resource,String message) {

        super(String.format("%s : %s",resource,message));
        this.resource = resource;
        this.message = message;
    }
}