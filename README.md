# Redis Product Cache

A Spring Boot 4 + Java 17 project that demonstrates Redis caching with `@Cacheable`, `@CachePut`, `@CacheEvict`, Docker Compose, cache TTL, and Actuator cache visibility.

## Tech Stack

- Java 17
- Spring Boot 4.0.6
- Spring Web, Validation, Actuator
- Spring Cache
- Spring Data Redis
- Redis 7
- Docker multi-stage builds
- Docker Compose
- JUnit 5

## What This Project Shows

- Using Redis as a Spring Boot cache provider
- Caching slow product lookups with `@Cacheable`
- Refreshing cached values with `@CachePut`
- Removing stale values with `@CacheEvict`
- Configuring cache TTL from environment variables
- Running Redis and Spring Boot together with Docker Compose
- Inspecting cache keys from the Redis CLI

## Run With Docker Compose

```bash
docker compose up --build
```

Services:

| Service | URL |
| --- | --- |
| API | `http://localhost:8082` |
| Redis | `localhost:6379` |

## Try The Cache

The first request waits about 1.2 seconds because the repository simulates a slow database call:

```bash
curl http://localhost:8082/api/products/1
```

Run it again. The second request should be much faster because Redis serves the cached result:

```bash
curl http://localhost:8082/api/products/1
```

Clear the product cache:

```bash
curl -X DELETE http://localhost:8082/api/products/cache
```

Create a product:

```bash
curl -X POST http://localhost:8082/api/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Caching Masterclass","category":"Courses","price":1299,"stock":9}'
```

## Inspect Redis

```bash
docker exec -it redis-product-cache-store redis-cli
```

Inside Redis CLI:

```text
KEYS *
GET products::1
TTL products::1
```

## Cache Practice Checklist

- Explain cache hit, cache miss, eviction, and TTL.
- Compare response time for first and second `GET /api/products/1` calls.
- Inspect Redis keys after reading a product.
- Update a product and confirm the cache value changes.
- Clear all cached products.
- Change `CACHE_TTL` in `compose.yaml` and observe key expiration.

## Useful Commands

```bash
docker compose ps
docker compose logs -f app
docker compose logs -f redis
docker exec -it redis-product-cache-store redis-cli KEYS '*'
docker compose down
docker compose down -v
```

## Test

```bash
mvn test
```

If Maven is not installed locally:

```bash
docker run --rm -v "$PWD:/workspace" -w /workspace -v maven_cache:/root/.m2 \
  maven:3.9.9-eclipse-temurin-17 mvn test
```
