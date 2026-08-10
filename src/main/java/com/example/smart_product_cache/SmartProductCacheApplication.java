package com.example.smart_product_cache;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class SmartProductCacheApplication {

	public static void main(String[] args) {

		SpringApplication.run(SmartProductCacheApplication.class, args);
	}

}
