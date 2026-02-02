package com.umutyenidil.approove.dto.response;

import lombok.Builder;

@Builder
public record JWTResponseDTO(
        String accessToken,
        String refreshToken
) {
}
