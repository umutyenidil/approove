package com.umutyenidil.approove.exception;

import com.umutyenidil.approove.dto.response.ErrorDetailDTO;
import lombok.Getter;

@Getter
public class SingleException extends RuntimeException {
    private final ErrorDetailDTO.Type type;
    private final String subject;
    private final String message;
    private final boolean localized;

    public SingleException(ErrorDetailDTO.Type type, String subject, String message) {
        super(message);
        this.type = type;
        this.subject = subject;
        this.message = message;
        this.localized = true;
    }

    public SingleException(ErrorDetailDTO.Type type, String subject, String message, boolean localized) {
        super(message);
        this.type = type;
        this.subject = subject;
        this.message = message;
        this.localized = localized;
    }
}