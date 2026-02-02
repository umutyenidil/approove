package com.umutyenidil.approove.service.impl;

import com.umutyenidil.approove.service.TokenBlacklistService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;

@Service
@RequiredArgsConstructor
@Slf4j
public class RedisTokenBlacklistService implements TokenBlacklistService {

    private final StringRedisTemplate redis;

    public void add(String token, Instant expiresAt) {
        if (token == null || expiresAt == null) return;
        Duration ttl = Duration.between(Instant.now(), expiresAt);
        if (ttl.isNegative() || ttl.isZero()) return;
        redis.opsForValue().set(token, "revoked", ttl);
    }

    public boolean contains(String token) {
        return token != null && Boolean.TRUE.equals(redis.hasKey(token));
    }
}