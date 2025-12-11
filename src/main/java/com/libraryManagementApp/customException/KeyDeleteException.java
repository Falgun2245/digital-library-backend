package com.libraryManagementApp.customException;

public class KeyDeleteException extends RuntimeException{

    private String message;

    public KeyDeleteException(String message) {

        super(String.format("%s",message));
        this.message = message;
    }
}
