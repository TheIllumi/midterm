![Expense Tracker API Banner](assets/images/banner.svg)

# Expense Tracker API

> A production-grade RESTful API service for personal and group expense management built with Java 17, Spring Boot 3, Spring Data JPA, and MySQL / H2.

[![Build Status](https://img.shields.io/badge/build-passing-brightgreen.svg)]()
[![Java 17](https://img.shields.io/badge/java-17-blue.svg)](https://www.oracle.com/java/)
[![Spring Boot 3.2](https://img.shields.io/badge/spring--boot-3.2.5-green.svg)](https://spring.io/projects/spring-boot)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

---

## 1. Visual Showcase & Demo

### System Architecture Overview
![System Architecture Diagram](assets/images/architecture_diagram.svg)


### OpenAPI Endpoints Overview
```
+-----------------------------------------------------------------------------------+
|  EXPENSE TRACKER REST API - OpenApi 3.0                                           |
+-----------------------------------------------------------------------------------+
|  POST   /api/v1/members       Register a new group member                         |
|  GET    /api/v1/members       Fetch all registered members                        |
|  POST   /api/v1/categories    Create an expense category                          |
|  GET    /api/v1/categories    Fetch all categories                                |
|  POST   /api/v1/expenses      Record a new expense (links Member + Category)      |
|  GET    /api/v1/expenses      Query expenses with filtration                      |
+-----------------------------------------------------------------------------------+
```


---

## 2. Overview & Motivation

Managing personal and group expenses efficiently requires a reliable, scalable, and type-safe backend service. The **Expense Tracker API** provides a modern RESTful backend designed to track shared costs, categorize expenditures, and manage group members.

Built with an emphasis on **clean code architecture**, **strict separation of concerns**, and **robust validation**, this service serves as a solid foundation for financial tracking mobile or web applications.

---

## 3. Features

* **Member Management**: Register, view, update, and remove members with strict email validation.
* **Category Organization**: Classify expenses into customized categories with unique constraints.
* **Expense Tracking**: Record expenditures linked to specific members and categories, complete with ISO date handling (`YYYY-MM-DD`) and precise decimal precision (`BigDecimal`).
* **Data Filtering**: Query expenses by member ID or category ID.
* **Global Error Handling**: Standardized RFC 7807 Problem Details error responses for bad requests, missing resources, and validation failures.
* **Interactive API Documentation**: Live Swagger UI for interactive endpoint testing and OpenAPI schema exploration.
* **Zero-Config Local Execution**: Default in-memory H2 profile allows immediate out-of-the-box testing without setting up an external database.

---

## 4. Tech Stack

* **Core Language**: Java 17 (LTS)
* **Framework**: Spring Boot 3.2.5
* **Web Layer**: Spring Web MVC
* **Data Access**: Spring Data JPA / Hibernate ORM
* **Database**: H2 (In-Memory for Dev/Test) & MySQL 8.x (Production)
* **Security & CORS**: Spring Security 6 (Stateless REST filter chain)
* **Documentation**: SpringDoc OpenAPI 3.0 (Swagger UI)
* **Validation**: Jakarta Bean Validation (`@Valid`, `@NotNull`, `@Email`, `@Positive`)
* **Utilities**: Project Lombok
* **Testing**: JUnit 5, AssertJ, Mockito, Spring Boot Test / MockMvc

---

## 5. Architecture Overview

The application strictly adheres to a multi-tiered architecture, enforcing separation between HTTP request handling, business logic, persistence mapping, and domain entities:

```mermaid
graph TD
    Client["HTTP Client / Frontend"] -->|HTTP / JSON| ControllerLayer["REST Controller Layer"]
    
    subgraph Spring Boot 3 Core
        ControllerLayer -->|DTO Validation| ServiceLayer["Service Layer"]
        ServiceLayer -->|Entity Management| RepositoryLayer["Spring Data JPA Repositories"]
        
        GlobalAdvice["Global Exception Handler"] -.->|RFC 7807 Exception Format| ControllerLayer
    end
    
    RepositoryLayer -->|Hibernate ORM| Database[("H2 / MySQL Database")]
```

For detailed architectural decisions and ADRs, see [`docs/architecture.md`](file:///d:/GitHub/midterm/docs/architecture.md) and [`docs/decisions.md`](file:///d:/GitHub/midterm/docs/decisions.md).

---

## 6. Project Documentation Index

For detailed guides, architectural specifications, and integration references, see:

* 📖 **[Setup & Installation Guide](docs/setup.md)**: Environment configuration, Maven wrapper, H2, and MySQL setup.
* 🚀 **[API Usage & Integration Guide](docs/usage.md)**: Request/response JSON payloads, status codes, and RFC 7807 error handling.
* 🛠️ **[Development & Contributor Guide](docs/development.md)**: Coding standards, layered architecture rules, testing, and git conventions.
* 🏗️ **[Architecture & System Design](docs/architecture.md)**: Comprehensive architectural diagrams and layer definitions.
* 📋 **[OpenAPI Endpoint Reference](docs/api.md)**: Complete endpoint summary table.
* 📑 **[Architecture Decision Records (ADRs)](docs/decisions.md)**: Key architectural choices and trade-offs.

---

## 7. Installation & Quickstart

See the full **[Setup & Installation Guide](docs/setup.md)** for detailed instructions.

### Quickstart (Zero-Configuration H2 In-Memory DB)

```bash
# Clone the repository
git clone https://github.com/sedmugen/expense-tracker-api.git
cd expense-tracker-api

# Build and run unit & integration tests
./mvnw clean test

# Launch application
./mvnw spring-boot:run
```

* **Swagger UI**: Access `http://localhost:8080/swagger-ui.html`
* **H2 Console**: Access `http://localhost:8080/h2-console` *(JDBC URL: `jdbc:h2:mem:expensetrackerdb`, Username: `sa`)*

---

## 8. API Endpoint Reference

See the **[API Usage Guide](docs/usage.md)** and **[OpenAPI Reference](docs/api.md)** for full request/response examples.

### Sample API Request

#### Create a Member (`POST /api/v1/members`)
```json
{
  "firstName": "Jane",
  "email": "jane.doe@example.com"
}
```

#### Record an Expense (`POST /api/v1/expenses`)
```json
{
  "date": "2026-08-09",
  "amount": 145.50,
  "description": "Weekly Grocery Shopping",
  "memberId": 1,
  "categoryId": 1
}
```

---

## 9. Roadmap

- [x] Initial Spring Boot 3 REST API implementation
- [x] Strongly typed DTO layer & Bean Validation
- [x] Global RFC 7807 Exception Handling
- [x] Swagger UI / OpenAPI 3.0 documentation
- [ ] JWT-based user authentication & registration
- [ ] Monthly expense budget summary reports
- [ ] Export expense history to CSV/PDF

---

## 10. License & Contributing

* **License**: Open-source software licensed under the [MIT License](LICENSE).
* **Contributing**: See [CONTRIBUTING.md](CONTRIBUTING.md) and [Development Guide](docs/development.md) for pull request guidelines.

