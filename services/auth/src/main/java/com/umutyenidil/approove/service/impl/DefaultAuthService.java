package com.umutyenidil.approove.service.impl;

import com.umutyenidil.approove.dto.request.LoginRequestDTO;
import com.umutyenidil.approove.dto.request.RegisterRequestDTO;
import com.umutyenidil.approove.dto.response.AuthResponse;
import com.umutyenidil.approove.dto.response.JWTResponseDTO;
import com.umutyenidil.approove.entity.Auth;
import com.umutyenidil.approove.exception.ConflictException;
import com.umutyenidil.approove.exception.UnauthorizedException;
import com.umutyenidil.approove.repository.AuthRepository;
import com.umutyenidil.approove.service.AuthService;
import com.umutyenidil.approove.service.JWTService;
import com.umutyenidil.approove.service.TokenBlacklistService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;

@Service
@RequiredArgsConstructor
@Slf4j
public class DefaultAuthService implements AuthService {

    private final AuthRepository authRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JWTService jwtService;
    private final TokenBlacklistService redisTokenBlacklistService;
    private final UserDetailsService userDetailsService;

    @Override
    public JWTResponseDTO login(LoginRequestDTO request) {
        var authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.email(),
                        request.password()
                )
        );

        var claims = new HashMap<String, Object>();
        var auth = (Auth) authentication.getPrincipal();

        var accessToken = jwtService.generateAccessToken(claims, auth);
        var refreshToken = jwtService.generateRefreshToken(claims, auth);

        return JWTResponseDTO.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();
    }

    public JWTResponseDTO register(RegisterRequestDTO request) {
        if (authRepository.findByEmail(request.email()).isPresent()){
            throw new ConflictException("email", "error.auth.emailexists");
        }

        Auth auth = authRepository.save(
                Auth.builder()
                        .email(request.email())
                        .password(passwordEncoder.encode(request.password()))
                        .build()
        );

        var claims = new HashMap<String, Object>();

        var accessToken = jwtService.generateAccessToken(claims, auth);
        var refreshToken = jwtService.generateRefreshToken(claims, auth);

        return JWTResponseDTO.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();
    }

    public JWTResponseDTO refreshToken(String refreshToken) {
        var email = jwtService.extractEmail(refreshToken);
        var auth = authRepository.findByEmail(email);

        if (auth.isEmpty()) throw new UnauthorizedException();

        var claims = new HashMap<String, Object>();

        return JWTResponseDTO.builder()
                .accessToken(jwtService.generateAccessToken(claims, auth.get()))
                .refreshToken(jwtService.generateRefreshToken(claims, auth.get()))
                .build();
    }

    public void logout(String token) {
        var email = jwtService.extractEmail(token);
        var auth = authRepository.findByEmail(email);

        if (auth.isEmpty()) throw new UnauthorizedException();

        var expiration = jwtService.extractExpiration(token);

        redisTokenBlacklistService.add(token, expiration.toInstant());
    }

    public AuthResponse validate(String authorizationHeader) {

        if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer "))
            throw new UnauthorizedException();

        String jwt = authorizationHeader.substring(7);

        if(redisTokenBlacklistService.contains(jwt)) throw new AuthorizationDeniedException("");

        String email = jwtService.extractEmail(jwt);

        if (email == null) throw new AuthorizationDeniedException("");

        UserDetails userDetails = userDetailsService.loadUserByUsername(email);

        if (!jwtService.isTokenValid(jwt, userDetails)) throw new AuthorizationDeniedException("");

        var auth = authRepository.findByEmail(email)
                .orElseThrow(UnauthorizedException::new);

        return AuthResponse.builder()
                .userId(auth.getId().toString())
                .build();
    }
}
