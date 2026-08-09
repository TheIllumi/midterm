# Changelog

All notable changes to the Expense Tracker REST API project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [1.0.0] - 2026-08-09

### Added
- Multi-tier Spring Boot 3 architecture with Controllers, Services, Repositories, and Entities.
- RESTful API endpoints for Member, Category, and Expense resource management.
- Strongly-typed Request and Response DTOs with `jakarta.validation` bean constraints.
- Global Exception Handler (`@RestControllerAdvice`) delivering standard RFC 7807 Problem Details error responses.
- Interactive OpenAPI 3.0 / Swagger UI documentation integration via SpringDoc.
- Multi-profile environment setup supporting in-memory H2 database for local testing and MySQL for production deployment.
- Stateless REST security configuration supporting CORS headers.
- Suite of unit tests (Mockito) and controller integration tests (MockMvc).

### Changed
- Refactored entity mapping relationships to enforce singular naming conventions (`member`, `category`).
- Converted date handling in Expense entity to ISO `LocalDate`.
- Parameterized database configuration via environment variables.
