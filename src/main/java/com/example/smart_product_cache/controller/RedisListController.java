package com.example.smart_product_cache.controller;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/redis/list")
public class RedisListController {

    private final RedisTemplate<String, Object> redisTemplate;

    public RedisListController(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @PostMapping("/{userId}/{productId}")
    public String addRecentlyViewedProduct(
            @PathVariable Long userId,
            @PathVariable Long productId) {

        String key = "recent-products:" + userId;

        redisTemplate.opsForList().leftPush(key, productId);

        // Keep only latest 5 products
        redisTemplate.opsForList().trim(key, 0, 4);

        return "Product added to recently viewed";
    }

    @GetMapping("/{userId}")
    public List<Object> getRecentlyViewedProducts(
            @PathVariable Long userId) {

        String key = "recent-products:" + userId;

        return redisTemplate.opsForList()
                .range(key, 0, -1);
    }

    @DeleteMapping("/{userId}/oldest")
    public String removeOldestProduct(
            @PathVariable Long userId) {

        String key = "recent-products:" + userId;

        redisTemplate.opsForList().rightPop(key);

        return "Oldest product removed";
    }
}