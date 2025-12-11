package com.libraryManagementApp.customException;

public class AlreadyExistException extends Exception {

    private String message;

    public AlreadyExistException(String message) {

        super(String.format("%s",message));
        this.message = message;
    }
}