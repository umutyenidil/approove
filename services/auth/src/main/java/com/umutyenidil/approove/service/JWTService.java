package com.umutyenidil.approove.service;

import com.umutyenidil.approove.entity.Auth;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.time.Instant;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

public interface JWTService {
    public String generateToken(Auth auth);

    public String generateAccessToken(Map<String, Object> claims, Auth auth);

    public String generateRefreshToken(Map<String, Object> claims, Auth auth);

    public boolean isTokenValid(String token, UserDetails userDetails);

    public String extractEmail(String token);

    public Date extractExpiration(String token);
}
