package com.example.calculation.service;

import com.example.calculation.model.CalculationResult;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CalculationCacheService {

    private final RedisTemplate<String, CalculationResult> redisTemplate;

    public void save(CalculationResult result) {
        String key = buildKey(result.getCandidateId());
        redisTemplate.opsForValue().set(key, result, Duration.ofHours(24));
    }

    public CalculationResult getByCandidateId(UUID candidateId) {
        return redisTemplate.opsForValue().get(buildKey(candidateId));
    }

    private String buildKey(UUID candidateId) {
        return "calculation:" + candidateId;
    }
}