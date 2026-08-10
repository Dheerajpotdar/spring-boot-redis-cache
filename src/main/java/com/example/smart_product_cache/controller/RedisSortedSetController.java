package com.example.smart_product_cache.controller;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/redis/sorted-set")
public class RedisSortedSetController {

    private final RedisTemplate<String, Object> redisTemplate;

    public RedisSortedSetController(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @PostMapping("/{productId}")
    public String addProduct(
            @PathVariable Long productId,
            @RequestParam double score) {

        String key = "product-ranking";

        redisTemplate.opsForZSet()
                .add(key, productId, score);

        return "Product added to ranking";
    }

    @GetMapping
    public Set<Object> getTopProducts() {

        String key = "product-ranking";

        return redisTemplate.opsForZSet()
                .reverseRange(key, 0, -1);
    }

    @GetMapping("/top/{count}")
    public Set<Object> getTopProducts(
            @PathVariable long count) {

        String key = "product-ranking";

        return redisTemplate.opsForZSet()
                .reverseRange(key, 0, count - 1);
    }

    @DeleteMapping("/{productId}")
    public String removeProduct(
            @PathVariable Long productId) {

        String key = "product-ranking";

        redisTemplate.opsForZSet()
                .remove(key, productId);

        return "Product removed from ranking";
    }
}