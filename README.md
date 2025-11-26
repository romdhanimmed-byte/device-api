# Devices API

Spring Boot 3 / Java 21 REST API that manages Device resources.

## Features

- Create, fetch, update (partial & full), delete devices
- Filter by brand and state
- Business rules:
    - creationTime cannot be updated
    - name and brand cannot be updated if device is IN_USE
    - IN_USE devices cannot be deleted
- Persistence: PostgreSQL via Spring Data JPA + Flyway migrations
- OpenAPI/Swagger UI
- Containerized with Docker & docker-compose
- Unit Tests

## Technologies Used:
Java 21 / Spring Boot 3
Spring Data JPA
postgresql 42.6.0
Docker & Docker Compose
JUnit 5 / Mockito
Maven


## Build & Run (locally)

Requirements: Java 21, Maven, Docker, Spring Boot, Flyway,

1. Build:
   mvn clean install -DskipTests
2. Run with local Postgres or Docker Compose:
   docker-compose up --build
   or run the jar:
   java -jar target/devices-api-1.0.0.jar

## API

After starting the app, Swagger UI is available at: http://localhost:8080/swagger-ui.html

## Notes and future improvements

Authentication & Authorization:

*
    - Add Basic Authentication for simple protected access.
*
    - Integrate JWT-based authentication for stateless security.
*
    - Implement Role-Based Access Control (RBAC):
*     ADMIN → full CRUD access
*     USER  → read-only access (GET endpoints)
*
    - Add security annotations (e.g., @PreAuthorize) per endpoint.

Input Validation:

*
    - Add field-level constraints (e.g., @NotBlank, @NotNull, @Size).
*
    - Return structured validation errors with ProblemDetail Object Of Spring Boot

Caching & Performance:

*
    - Add Spring Cache to reduce repetitive DB queries.
*
    - Add caching for getAll(), getByBrand(), getByState().

Pagination & Filtering:

*
    - Replace getAll() with paginated endpoint using Pageable.
*
    - Add dynamic filtering by brand, state, name, dateCreated, etc.

Observability:

*
    - Enable Spring Boot Actuator for health/metrics/logs.
*
    - Add Micrometer + Prometheus/Grafana integration.
