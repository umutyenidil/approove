package com.umutyenidil.approove.controller;

import com.umutyenidil.approove.dto.response.SuccessResponseDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {


    @GetMapping
    public ResponseEntity<SuccessResponseDTO<String>> getAuth() {
       return ResponseEntity.ok(SuccessResponseDTO.of("Message"));
    }
}
