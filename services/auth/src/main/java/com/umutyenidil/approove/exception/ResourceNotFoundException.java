package com.umutyenidil.approove.exception;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String messageCode) {
        super(messageCode);
    }
}
