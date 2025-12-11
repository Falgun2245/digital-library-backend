package com.libraryManagementApp.customException;

public class IdNotFoundException extends RuntimeException {

    private String message;
    private Long resource;

    public IdNotFoundException(String message , Long resource) {

        super(String.format("ID : %d %s" , resource , message));
        this.message = message;
        this.resource = resource;
    }
}