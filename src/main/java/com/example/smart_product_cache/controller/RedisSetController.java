package com.example.smart_product_cache.controller;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/redis/set")
public class RedisSetController {

    private final RedisTemplate<String, Object> redisTemplate;

    public RedisSetController(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @PostMapping("/{productId}/tags")
    public String addTag(
            @PathVariable Long productId,
            @RequestParam String tag) {

        String key = "product:" + productId + ":tags";

        redisTemplate.opsForSet().add(key, tag);

        return "Tag added";
    }

    @GetMapping("/{productId}/tags")
    public Set<Object> getTags(@PathVariable Long productId) {

        String key = "product:" + productId + ":tags";

        return redisTemplate.opsForSet().members(key);
    }

    @GetMapping("/{productId}/tags/{tag}")
    public boolean checkTag(
            @PathVariable Long productId,
            @PathVariable String tag) {

        String key = "product:" + productId + ":tags";

        return Boolean.TRUE.equals(
                redisTemplate.opsForSet().isMember(key, tag)
        );
    }

    @DeleteMapping("/{productId}/tags")
    public String removeTag(
            @PathVariable Long productId,
            @RequestParam String tag) {

        String key = "product:" + productId + ":tags";

        redisTemplate.opsForSet().remove(key, tag);

        return "Tag removed";
    }
}