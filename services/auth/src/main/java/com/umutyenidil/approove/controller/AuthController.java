package com.umutyenidil.approove.controller;

import com.umutyenidil.approove.dto.request.RegisterRequestDTO;
import com.umutyenidil.approove.dto.response.SuccessResponseDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    @PostMapping("/register")
    public ResponseEntity<SuccessResponseDTO<String>> register(
            @Valid @RequestBody RegisterRequestDTO request
    ) {
        return ResponseEntity.ok(SuccessResponseDTO.of("Message"));
    }
}
