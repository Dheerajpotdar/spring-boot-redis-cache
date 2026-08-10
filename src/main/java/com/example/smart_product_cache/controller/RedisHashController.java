package com.example.smart_product_cache.controller;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/redis/hash")
public class RedisHashController {

    private final RedisTemplate<String, Object> redisTemplate;

    public RedisHashController(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @PostMapping("/{productId}")
    public String createHash(
            @PathVariable Long productId,
            @RequestParam String name,
            @RequestParam double price,
            @RequestParam String category) {

        String key = "hash:product:" + productId;

        redisTemplate.opsForHash().put(key, "name", name);
        redisTemplate.opsForHash().put(key, "price", price);
        redisTemplate.opsForHash().put(key, "category", category);

        return "Product stored as Redis Hash";
    }

    @GetMapping("/{productId}")
    public Map<Object, Object> getHash(@PathVariable Long productId) {

        String key = "hash:product:" + productId;

        return redisTemplate.opsForHash().entries(key);
    }

    @GetMapping("/{productId}/{field}")
    public Object getField(
            @PathVariable Long productId,
            @PathVariable String field) {

        String key = "hash:product:" + productId;

        return redisTemplate.opsForHash().get(key, field);
    }

    @DeleteMapping("/{productId}/{field}")
    public String deleteField(
            @PathVariable Long productId,
            @PathVariable String field) {

        String key = "hash:product:" + productId;

        redisTemplate.opsForHash().delete(key, field);

        return "Field deleted from Redis Hash";
    }
}