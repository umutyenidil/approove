package com.umutyenidil.approove.service;

import com.umutyenidil.approove.dto.request.LoginRequestDTO;
import com.umutyenidil.approove.dto.request.RegisterRequestDTO;
import com.umutyenidil.approove.dto.response.JWTResponseDTO;

public interface AuthService {
    JWTResponseDTO register(RegisterRequestDTO request);

    JWTResponseDTO login(LoginRequestDTO request);
}
