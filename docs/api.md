# API Documentation Reference

The Expense Tracker API endpoints are documented interactively via OpenAPI 3.0 (Swagger UI).

* **Interactive Swagger UI**: `http://localhost:8080/swagger-ui.html`
* **OpenAPI Schema (JSON)**: `http://localhost:8080/v3/api-docs`

---

## Resource Summary

### 1. Members (`/api/members`)

| Method | Endpoint | Description | Status Code |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/members` | Retrieve all registered members | `200 OK` |
| `GET` | `/api/members/{id}` | Retrieve member details by ID | `200 OK` / `404 Not Found` |
| `POST` | `/api/members` | Create a new member | `201 Created` / `400 Bad Request` / `409 Conflict` |
| `PUT` | `/api/members/{id}` | Update an existing member | `200 OK` / `404 Not Found` |
| `DELETE` | `/api/members/{id}` | Delete a member by ID | `204 No Content` / `404 Not Found` |

### 2. Categories (`/api/categories`)

| Method | Endpoint | Description | Status Code |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/categories` | Retrieve all expense categories | `200 OK` |
| `GET` | `/api/categories/{id}` | Retrieve category details by ID | `200 OK` / `404 Not Found` |
| `POST` | `/api/categories` | Create a new category | `201 Created` / `400 Bad Request` / `409 Conflict` |
| `PUT` | `/api/categories/{id}` | Update an existing category | `200 OK` / `404 Not Found` |
| `DELETE` | `/api/categories/{id}` | Delete a category by ID | `204 No Content` / `404 Not Found` |

### 3. Expenses (`/api/expenses`)

| Method | Endpoint | Description | Status Code |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/expenses` | Retrieve all recorded expenses | `200 OK` |
| `GET` | `/api/expenses/{id}` | Retrieve expense details by ID | `200 OK` / `404 Not Found` |
| `GET` | `/api/expenses/member/{id}` | Retrieve expenses by member ID | `200 OK` / `404 Not Found` |
| `GET` | `/api/expenses/category/{id}` | Retrieve expenses by category ID | `200 OK` / `404 Not Found` |
| `POST` | `/api/expenses` | Record a new expense | `201 Created` / `400 Bad Request` / `404 Not Found` |
| `PUT` | `/api/expenses/{id}` | Update an existing expense | `200 OK` / `404 Not Found` |
| `DELETE` | `/api/expenses/{id}` | Delete an expense by ID | `204 No Content` / `404 Not Found` |
