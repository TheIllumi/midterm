# Architecture Documentation

## Overview

The Expense Tracker API is built on a clean, layered Spring Boot 3 architecture designed for high maintainability, testability, and strict separation of concerns.

![System Architecture Diagram](../assets/images/architecture_diagram.svg)

```mermaid
graph TD
    Client["Client / Frontend Application"] -->|HTTP / JSON| ControllerLayer["Controller Layer"]
    
    subgraph Spring Boot Application
        ControllerLayer -->|Validates Request DTOs| ServiceLayer["Service Layer"]
        ServiceLayer -->|Domain Business Logic| RepositoryLayer["Repository Layer"]
        ServiceLayer -->|DTO Mapping| ControllerLayer
        
        GlobalHandler["Global Exception Handler"] -.->|Intercepts Exceptions| ControllerLayer
    end
    
    RepositoryLayer -->|Spring Data JPA / Hibernate| Database[("Database: H2 / MySQL")]
```


## Layer Definitions

1. **Controller Layer (`controller/`)**:
   * Accepts incoming HTTP requests.
   * Enforces request body validation using `@Valid` and Bean Validation annotations.
   * Maps DTO responses into standardized `ResponseEntity` structures with appropriate HTTP status codes (200 OK, 201 Created, 204 No Content).

2. **Service Layer (`service/`)**:
   * Implements core domain logic and transactional boundaries (`@Transactional`).
   * Manages conversion between internal JPA `@Entity` domain objects and external Data Transfer Objects (`DTO`).
   * Throws domain-specific runtime exceptions (`ResourceNotFoundException`, `DuplicateResourceException`).

3. **Repository Layer (`repository/`)**:
   * Extends Spring Data JPA's `JpaRepository` interface.
   * Encapsulates persistence queries (`findByMember_Id`, `existsByEmail`).

4. **Global Exception Handling (`exception/`)**:
   * Intercepts exceptions application-wide using `@RestControllerAdvice`.
   * Formats error payloads according to standard RFC 7807 Problem Details.
