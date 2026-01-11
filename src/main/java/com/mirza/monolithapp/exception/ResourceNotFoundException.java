package com.mirza.monolithapp.exception;

public class ResourceNotFoundException extends RuntimeException{

    public ResourceNotFoundException( String message) {
        super(message);
    }
}
