package com.example.smart_product_cache.controller;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/redis")
public class RedisTestController {

    private final StringRedisTemplate redisTemplate;

    public RedisTestController(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @PostMapping("/test")
    public String testRedis() {

        redisTemplate.opsForValue()
                .set("test-key", "Redis is working!");

        return "Value stored in Redis";
    }

    @GetMapping("/test")
    public String getRedisValue() {

        return redisTemplate.opsForValue()
                .get("test-key");
    }
}