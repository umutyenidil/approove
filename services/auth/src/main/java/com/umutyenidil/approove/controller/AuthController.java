package com.umutyenidil.approove.controller;

import com.umutyenidil.approove.dto.request.LoginRequestDTO;
import com.umutyenidil.approove.dto.request.RegisterRequestDTO;
import com.umutyenidil.approove.dto.response.SuccessResponseDTO;
import com.umutyenidil.approove.dto.response.JWTResponseDTO;
import com.umutyenidil.approove.service.impl.DefaultAuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final DefaultAuthService authService;

    @PostMapping("/register")
    public ResponseEntity<SuccessResponseDTO<JWTResponseDTO>> register(
            @Valid @RequestBody RegisterRequestDTO request
    ) {
        JWTResponseDTO result = authService.register(request);

        return ResponseEntity.ok(SuccessResponseDTO.of(result));
    }

    @PostMapping("/login")
    public ResponseEntity<SuccessResponseDTO<JWTResponseDTO>> login(
            @Valid @RequestBody LoginRequestDTO request
    ) {
        JWTResponseDTO result = authService.login(request);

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
