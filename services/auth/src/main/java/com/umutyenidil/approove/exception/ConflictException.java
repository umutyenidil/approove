package com.umutyenidil.approove.exception;

import lombok.Getter;

@Getter
public class ConflictException extends RuntimeException {
    private final String subject;

    public ConflictException(String subject, String message) {
        this.subject = subject;
        super(message);
    }
}
