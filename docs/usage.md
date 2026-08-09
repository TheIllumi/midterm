# API Usage & Integration Guide

This guide provides practical request/response examples and usage patterns for integrating with the **Expense Tracker REST API**.

---

## 1. Base URL & API Conventions

* **Base URL**: `http://localhost:8080`
* **Versioned Base Path**: `/api/v1` (Legacy unversioned endpoints `/api/...` supported via URL alias)
* **Headers**:
  * `Content-Type: application/json`
  * `Accept: application/json`

---

## 2. Endpoints & Code Examples

### 2.1 Member Resource (`/api/v1/members`)

#### 1. Register Member (`POST /api/v1/members`)

**Request**:
```http
POST /api/v1/members HTTP/1.1
Host: localhost:8080
Content-Type: application/json

{
  "firstName": "Alex",
  "email": "alex.morgan@example.com"
}
```

**Response (`201 Created`)**:
```json
{
  "id": 1,
  "firstName": "Alex",
  "email": "alex.morgan@example.com"
}
```

#### 2. Get All Members (`GET /api/v1/members`)

**Response (`200 OK`)**:
```json
[
  {
    "id": 1,
    "firstName": "Alex",
    "email": "alex.morgan@example.com"
  }
]
```

---

### 2.2 Category Resource (`/api/v1/categories`)

#### 1. Create Category (`POST /api/v1/categories`)

**Request**:
```http
POST /api/v1/categories HTTP/1.1
Host: localhost:8080
Content-Type: application/json

{
  "name": "Travel & Lodging",
  "description": "Flights, train tickets, and hotel bookings"
}
```

**Response (`201 Created`)**:
```json
{
  "id": 1,
  "name": "Travel & Lodging",
  "description": "Flights, train tickets, and hotel bookings"
}
```

---

### 2.3 Expense Resource (`/api/v1/expenses`)

#### 1. Record Expense (`POST /api/v1/expenses`)

**Request**:
```http
POST /api/v1/expenses HTTP/1.1
Host: localhost:8080
Content-Type: application/json

{
  "date": "2026-08-09",
  "amount": 289.50,
  "description": "Flight Ticket to Tech Conference",
  "memberId": 1,
  "categoryId": 1
}
```

**Response (`201 Created`)**:
```json
{
  "id": 1,
  "date": "2026-08-09",
  "amount": 289.50,
  "description": "Flight Ticket to Tech Conference",
  "member": {
    "id": 1,
    "firstName": "Alex",
    "email": "alex.morgan@example.com"
  },
  "category": {
    "id": 1,
    "name": "Travel & Lodging",
    "description": "Flights, train tickets, and hotel bookings"
  }
}
```

#### 2. Get Expenses by Member (`GET /api/v1/expenses/member/{memberId}`)

**Response (`200 OK`)**:
```json
[
  {
    "id": 1,
    "date": "2026-08-09",
    "amount": 289.50,
    "description": "Flight Ticket to Tech Conference",
    "member": {
      "id": 1,
      "firstName": "Alex",
      "email": "alex.morgan@example.com"
    },
    "category": {
      "id": 1,
      "name": "Travel & Lodging",
      "description": "Flights, train tickets, and hotel bookings"
    }
  }
]
```

---

## 3. Standardized Error Responses (RFC 7807)

When an error occurs, the API returns a structured JSON payload conforming to **RFC 7807 Problem Details**.

### 3.1 Resource Not Found (`404 Not Found`)
```json
{
  "timestamp": "2026-08-09T17:10:00.123456",
  "status": 404,
  "error": "Not Found",
  "message": "Member not found with id: '99'",
  "path": "/api/v1/members/99"
}
```

### 3.2 Duplicate Email / Unique Constraint Violation (`409 Conflict`)
```json
{
  "timestamp": "2026-08-09T17:10:05.654321",
  "status": 409,
  "error": "Conflict",
  "message": "Member with email 'alex.morgan@example.com' already exists",
  "path": "/api/v1/members"
}
```

### 3.3 Validation Failure (`400 Bad Request`)
```json
{
  "timestamp": "2026-08-09T17:10:10.987654",
  "status": 400,
  "error": "Validation Failed",
  "message": "Input validation errors occurred",
  "path": "/api/v1/expenses",
  "fieldErrors": {
    "amount": "Amount must be greater than zero",
    "memberId": "Member ID is required"
  }
}
```
