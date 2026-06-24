# Marketplace Backend

A Spring Boot 3.5 backend written in Kotlin (Gradle Kotlin DSL).

## Stack

- Kotlin 1.9.25 on Java 17 (Gradle toolchain auto-provisions the JDK)
- Spring Boot 3.5.15 — Web, Data JPA, Validation, Actuator
- H2 in-memory database by default; PostgreSQL via the `postgres` profile

## Requirements

A **JDK 17+** must be available to run Gradle (the Spring Boot Gradle plugin requires it).
The bundled Gradle wrapper (`./gradlew`) downloads Gradle itself.

If `java -version` already reports 17 or newer, you're set. Otherwise point Gradle at a
JDK 17 by adding this line to a (git-ignored) `gradle.properties`:

```properties
org.gradle.java.home=/path/to/jdk-17
```

> This repo was bootstrapped on a machine without JDK 17, so a local Temurin 17 was
> downloaded into `.jdk/` and referenced from `gradle.properties` — both are git-ignored
> and machine-specific. Replace with your own JDK 17 path or a system install.

## Run

```bash
./gradlew bootRun
```

App starts on http://localhost:8080. H2 console: http://localhost:8080/h2-console
(JDBC URL `jdbc:h2:mem:marketplace`, user `sa`, empty password).

### Run against PostgreSQL

```bash
DB_URL=jdbc:postgresql://localhost:5432/marketplace \
DB_USERNAME=marketplace DB_PASSWORD=marketplace \
./gradlew bootRun --args='--spring.profiles.active=postgres'
```

## Test & build

```bash
./gradlew test      # run tests
./gradlew build     # compile, test, and produce the jar in build/libs
```

## API

| Method | Path                 | Description          |
|--------|----------------------|----------------------|
| GET    | `/api/products`      | List products        |
| GET    | `/api/products/{id}` | Get one product      |
| POST   | `/api/products`      | Create a product     |
| DELETE | `/api/products/{id}` | Delete a product     |

Example:

```bash
curl -X POST http://localhost:8080/api/products \
  -H 'Content-Type: application/json' \
  -d '{"name":"Wireless Mouse","description":"Ergonomic 2.4GHz mouse","price":29.99,"stock":120}'
```

## Project layout

```
src/main/kotlin/com/amazun/marketplace
├── MarketplaceBackendApplication.kt   # entrypoint
├── common/                            # cross-cutting: errors, handlers
└── product/                           # product feature slice
    ├── Product.kt                     # JPA entity
    ├── ProductRepository.kt           # Spring Data repository
    ├── ProductDtos.kt                 # request/response DTOs + validation
    ├── ProductService.kt              # business logic
    └── ProductController.kt           # REST endpoints
```
