# Spring Boot Redis Cache

A practical Spring Boot project focused on learning and implementing **Redis caching** and Redis data structures through a Product Management API.

The project demonstrates both **manual Redis operations using `RedisTemplate`** and **Spring Cache abstraction** using `@Cacheable`, `@CachePut`, and `@CacheEvict`.

## 🚀 Tech Stack

* Java 17
* Spring Boot 3.5.5
* Spring Web
* Spring Data JPA
* Spring Data Redis
* PostgreSQL
* Redis
* Docker
* Swagger / OpenAPI
* Maven

---

## 📌 Project Objective

The main objective of this project is to understand how Redis can be integrated with a Spring Boot application to:

* Reduce unnecessary database calls
* Improve read performance
* Store frequently accessed data in memory
* Manage cache expiration
* Handle cache updates and invalidation
* Work with different Redis data structures

---

## 🏗️ Architecture

```text
                Client
                  |
                  v
          Spring Boot REST API
                  |
                  v
             ProductService
              /         \
             /           \
            v             v
       Redis Cache    PostgreSQL
            |
            v
     Cached Product
```

### Cache Hit

```text
Client
  |
  v
Spring Boot
  |
  v
Redis
  |
  v
Cache HIT
  |
  v
Return Product
```

### Cache Miss

```text
Client
  |
  v
Spring Boot
  |
  v
Redis
  |
  | Cache MISS
  v
PostgreSQL
  |
  v
Store result in Redis
  |
  v
Return Product
```

---

# 🔥 Features

## Product Management

* Create Product
* Get Product by ID
* Get All Products
* Update Product
* Delete Product

## Redis Implementation

### RedisTemplate

Implemented manual Redis operations using:

```java
RedisTemplate<String, Object>
```

Used for:

* Storing values
* Reading values
* Updating cache
* Deleting cache entries
* Working with Redis data structures

---

# 🧠 Redis Data Structures

The project explores the major Redis data structures.

| Redis Data Structure | Concept Demonstrated      |
| -------------------- | ------------------------- |
| String               | Key-value storage         |
| Hash                 | Field-value based storage |
| List                 | Ordered collection        |
| Set                  | Unique values             |
| Sorted Set           | Score-based ranking       |

### String

Example:

```text
product:8 → Product
```

### Hash

Used for storing multiple fields under a Redis key.

### List

Used for ordered collections.

### Set

Used when duplicate values should not be stored.

### Sorted Set

Used for ranking and score-based ordering.

Example:

```text
Product 7 → 950
Product 6 → 900
Product 5 → 850
```

---

# ⚡ Spring Cache

Spring's caching abstraction was implemented using:

## `@Cacheable`

Used to avoid unnecessary database calls.

```java
@Cacheable(value = "products", key = "#id")
public Product getProductUsingSpringCache(Long id) {
    return productRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Product not found"));
}
```

### Flow

```text
First Request
     ↓
Cache MISS
     ↓
PostgreSQL
     ↓
Redis
```

```text
Second Request
     ↓
Cache HIT
     ↓
Redis
```

---

## `@CachePut`

Used when the database and cache need to be updated together.

```java
@CachePut(value = "products", key = "#id")
public Product updateProduct(Long id, Product product) {
    // update product
}
```

Flow:

```text
Update Request
      ↓
PostgreSQL UPDATE
      ↓
Updated Product
      ↓
Redis Cache UPDATE
```

---

## `@CacheEvict`

Used to remove stale data from the cache.

```java
@CacheEvict(value = "products", key = "#id")
public void deleteProduct(Long id) {
    productRepository.deleteById(id);
}
```

Flow:

```text
Delete Product
      ↓
PostgreSQL DELETE
      ↓
Redis Cache DELETE
```

---

# ⏱️ TTL — Time To Live

The project also demonstrates Redis key expiration.

Example:

```java
redisTemplate.opsForValue()
        .set(
                key,
                product,
                60,
                TimeUnit.SECONDS
        );
```

The cached value automatically expires after **60 seconds**.

Redis commands explored:

```redis
TTL key
PTTL key
EXPIRE key 60
PERSIST key
```

---

# 🔄 Serialization

Redis needs to serialize Java objects before storing them.

The project initially demonstrated the serialization issue with the default JDK serializer and then configured JSON serialization for cached objects.

Concept:

```text
Java Object
     ↓
JSON Serialization
     ↓
Redis
```

This makes cached objects easier to inspect and work with.

---

# 🐳 Running Redis with Docker

Start Redis:

```bash
docker run --name redis-learning -p 6379:6379 -d redis
```

Check the container:

```bash
docker ps
```

Access Redis CLI:

```bash
docker exec -it redis-learning redis-cli
```

Check keys:

```redis
KEYS *
```

Check TTL:

```redis
TTL key
```

---

# ⚙️ Configuration

Example Redis configuration:

```properties
spring.data.redis.host=localhost
spring.data.redis.port=6379
spring.cache.type=redis
```

PostgreSQL is used as the primary persistent database, while Redis is used as the caching layer.

---

# 📚 Key Concepts Learned

* Redis fundamentals
* Redis architecture
* Redis key-value storage
* Redis data structures
* RedisTemplate
* Cache Hit
* Cache Miss
* Cache-aside pattern
* Spring Cache abstraction
* `@Cacheable`
* `@CachePut`
* `@CacheEvict`
* TTL
* Key expiration
* Cache invalidation
* Serialization
* JSON serialization
* Redis with Spring Boot
* Redis with PostgreSQL
* Dockerized Redis

---

# 🎯 Interview Concepts

This project was specifically built to understand Redis concepts commonly discussed in backend and Spring Boot interviews.

Important topics covered:

```text
Redis
  ↓
Caching
  ↓
Cache Hit / Cache Miss
  ↓
Redis Data Structures
  ↓
RedisTemplate
  ↓
Spring Cache
  ↓
@Cacheable
@CachePut
@CacheEvict
  ↓
TTL
  ↓
Serialization
  ↓
Cache Invalidation
```

---

# 🔮 Future Improvements

Potential extensions for further Redis learning:

* Redis eviction policies
* Redis Pub/Sub
* Redis Streams
* Distributed locking
* Redis rate limiting
* Redis with Spring Boot microservices
* Redis Cluster
* Redis Sentinel
* Distributed caching

---

## 👨‍💻 Author

**Dheeraj Potdar**

Backend Developer | Java | Spring Boot | Redis | Microservices
