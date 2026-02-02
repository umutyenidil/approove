package com.umutyenidil.approove.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.Builder;

@Builder
public record LoginRequestDTO(
        @NotEmpty(message = "{error.auth.validation.email.notempty}")
        @Email(message = "{error.auth.validation.email}")
        String email,
        @NotEmpty(message = "{error.auth.validation.password.notempty}")
        String password
) {
}