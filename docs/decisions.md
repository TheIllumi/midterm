# Architecture Decision Records (ADRs)

## ADR-001: Separation of DTOs and JPA Domain Entities

* **Status**: Accepted
* **Context**: Entities were directly exposed in REST controllers, leading to coupling of database schemas with API contracts, potential N+1 lazy loading issues during JSON serialization, and lack of input validation.
* **Decision**: Implement separate `RequestDTO` and `ResponseDTO` models for every domain resource (`Member`, `Category`, `Expense`). Controllers interact exclusively with DTOs.
* **Consequences**: Improved security, precise API payload contracts, decoupling of persistence schemas from client contracts, and simplified Bean Validation.

## ADR-002: ISO Date (`LocalDate`) Representation

* **Status**: Accepted
* **Context**: Dates in the legacy codebase were represented as raw `String` values, preventing date parsing, range filtering, and validation.
* **Decision**: Convert `Expense.date` to Java 8+ `java.time.LocalDate` mapped to SQL `DATE` type.
* **Consequences**: Standardized ISO-8601 string formatting (`YYYY-MM-DD`) in JSON, strict date validation, and support for temporal queries.

## ADR-003: Dual Spring Profiles (H2 & MySQL)

* **Status**: Accepted
* **Context**: Application required a local MySQL instance to start up, causing friction for quick demonstrations, code reviews, and automated testing.
* **Decision**: Introduce Spring Profiles: `h2` (in-memory, active by default for immediate out-of-the-box execution) and `mysql` (externalized via environment variables for production).
* **Consequences**: Zero-setup local execution for reviewers while maintaining production support for MySQL.
