package com.umutyenidil.approove.controller;

import com.umutyenidil.approove.dto.request.RegisterRequestDTO;
import com.umutyenidil.approove.dto.response.JWTResponseDTO;
import com.umutyenidil.approove.dto.response.SuccessResponseDTO;
import com.umutyenidil.approove.dto.response.TokenResponse;
import com.umutyenidil.approove.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<SuccessResponseDTO<TokenResponse>> register(
            @Valid @RequestBody RegisterRequestDTO request
    ) {
        TokenResponse result = authService.register(request);

        return ResponseEntity.ok(SuccessResponseDTO.of(result));
    }

    @DeleteMapping("/logout")
    public ResponseEntity<?> logout(
            @RequestHeader("Authorization") String bearerToken
    ) {
        authService.logout(bearerToken.substring(7));

        return ResponseEntity.noContent().build();
    }
}
