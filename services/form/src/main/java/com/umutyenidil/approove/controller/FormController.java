package com.umutyenidil.approove.controller;

import com.umutyenidil.approove.dto.response.SuccessResponseDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/forms")
public class FormController {

    @PostMapping
    public ResponseEntity<SuccessResponseDTO<String>> createForm() {
        return ResponseEntity.ok(SuccessResponseDTO.of("Hello world"));
    }
}
