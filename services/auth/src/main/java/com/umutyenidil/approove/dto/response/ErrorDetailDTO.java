package com.umutyenidil.approove.dto.response;

import lombok.Builder;

@Builder
public record ErrorDetailDTO(
        ErrorType type,
        String subject,
        String message
) {
    public enum ErrorType {
        SERVER,
        VALIDATION,
        NOT_FOUND
    }
}