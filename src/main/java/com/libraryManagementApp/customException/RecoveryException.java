package com.libraryManagementApp.customException;

public class RecoveryException extends RuntimeException{

    private String message;

    public RecoveryException(String message) {

        super(String.format("%s",message));
        this.message=message;
    }
}