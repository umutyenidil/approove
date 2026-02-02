package com.umutyenidil.approove.dto.response;

import lombok.Builder;

@Builder
public record AuthResponse(
        String userId
) {
}
