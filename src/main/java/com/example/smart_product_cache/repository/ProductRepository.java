package com.example.smart_product_cache.repository;

import com.example.smart_product_cache.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}