# Development & Contributor Guide

This document outlines coding standards, repository organization, git commit policies, and testing practices for developers contributing to the **Expense Tracker REST API**.

---

## 1. Project Directory Architecture

```
src/main/java/io/sedmugen/expensetracker/
├── config/             # Spring Security, OpenAPI, CORS configuration beans
├── controller/         # REST Controllers handling HTTP requests and DTOs
├── dto/                # Request and Response Data Transfer Objects
├── entity/             # JPA Domain Entities (@Entity)
├── exception/          # Custom domain runtime exceptions and @RestControllerAdvice
├── repository/         # Spring Data JPA Repository interfaces
├── service/            # Service interfaces and implementations
└── ExpenseTrackerApplication.java
```

---

## 2. Coding & Architectural Rules

1. **DTO & Entity Isolation**:
   * Never return `@Entity` objects directly from `@RestController` endpoints.
   * DTOs must contain Bean Validation annotations (`jakarta.validation.constraints.*`).
2. **Dependency Injection**:
   * Use constructor injection via Lombok `@RequiredArgsConstructor` instead of `@Autowired` field injection.
3. **Layer Responsibility**:
   * **Controllers**: HTTP status mapping, request validation (`@Valid`), OpenAPI annotations (`@Tag`, `@Operation`).
   * **Services**: Transactional boundaries (`@Transactional`), business rules, entity mapping.
   * **Repositories**: Data persistence queries extending `JpaRepository`.
4. **Exception Handling**:
   * Throw specific domain exceptions (`ResourceNotFoundException`, `DuplicateResourceException`).
   * Do not catch exceptions silently in controllers or swallow errors.

---

## 3. Git Workflow & Conventional Commits

All changes must follow [Conventional Commit Specification](https://www.conventionalcommits.org/):

```
<type>(<scope>): <short description>
```

### Approved Categories:
* `feat`: New feature or endpoint implementation.
* `fix`: Bug fix.
* `refactor`: Code change that neither fixes a bug nor adds a feature.
* `docs`: Documentation updates.
* `test`: Adding or updating unit/integration tests.
* `build`: Maven dependencies or build config changes.
* `chore`: Maintenance tasks.

### Commit Rules:
* Use imperative mood ("add member endpoint", not "added member endpoint").
* Keep summary under 72 characters.
* One logical change per commit.

---

## 4. Testing Guidelines

Maintain high test coverage across Service unit tests and Controller integration tests.

```bash
# Execute unit & integration tests
./mvnw test

# Run a specific test class
./mvnw test -Dtest=ExpenseControllerIntegrationTest
```

### Writing Tests:
* **Service Unit Tests**: Use Mockito `@ExtendWith(MockitoExtension.class)` and `@Mock`.
* **Controller Integration Tests**: Use `@SpringBootTest`, `@AutoConfigureMockMvc`, and `@ActiveProfiles("h2")`.
