package com.example.smart_product_cache.service;

import com.example.smart_product_cache.entity.Product;
import com.example.smart_product_cache.repository.ProductRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.CachePut;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final RedisTemplate<String, Object> redisTemplate;

    public ProductService(
            ProductRepository productRepository,
            RedisTemplate<String, Object> redisTemplate) {

        this.productRepository = productRepository;
        this.redisTemplate = redisTemplate;
    }

    public Product createProduct(Product product) {

        Product savedProduct = productRepository.save(product);

        redisTemplate.opsForValue()
                .set(
                        getProductKey(savedProduct.getId()),
                        savedProduct,
                        60,
                        java.util.concurrent.TimeUnit.SECONDS
                );

        return savedProduct;
    }

    public Product getProductById(Long id) {

        String key = getProductKey(id);

        // 1. Check Redis
        Product cachedProduct =
                (Product) redisTemplate.opsForValue().get(key);

        // 2. Cache HIT
        if (cachedProduct != null) {
            System.out.println("CACHE HIT - Product found in Redis");
            return cachedProduct;
        }

        // 3. Cache MISS
        System.out.println("CACHE MISS - Fetching from PostgreSQL");

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // 4. Store product in Redis
        redisTemplate.opsForValue()
                .set(
                        key,
                        product,
                        60,
                        java.util.concurrent.TimeUnit.SECONDS
                );

        return product;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @CachePut(value = "products", key = "#id")
    public Product updateProduct(Long id, Product product) {

        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        existingProduct.setName(product.getName());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setCategory(product.getCategory());

        return productRepository.save(existingProduct);
    }

    @CacheEvict(value = "products", key = "#id")
    public void deleteProduct(Long id) {

        productRepository.deleteById(id);
    }
    private String getProductKey(Long id) {
        return "product:" + id;
    }
    @Cacheable(value = "products", key = "#id")
    public Product getProductUsingSpringCache(Long id) {

        System.out.println("DATABASE CALL - Fetching product from PostgreSQL");

        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

}