package com.umutyenidil.approove.exception;

import com.umutyenidil.approove.dto.response.ErrorDetailDTO;
import lombok.Getter;

//@Builder
@Getter
public class SingleValidationException extends RuntimeException {
    private final ErrorDetailDTO.Type type;
    private final String subject;
    private final String message;
    private final boolean localized;

    public SingleValidationException(String subject, String message) {
        super(message);
        this.type = ErrorDetailDTO.Type.VALIDATION;
        this.subject = subject;
        this.message = message;
        this.localized = true;
    }

    public SingleValidationException(String subject, String message, boolean localized) {
        super(message);
        this.type = ErrorDetailDTO.Type.VALIDATION;
        this.subject = subject;
        this.message = message;
        this.localized = localized;
    }
}