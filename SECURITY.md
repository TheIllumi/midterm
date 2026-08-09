# Security Policy

## Supported Versions

The following versions of the **Expense Tracker REST API** are currently supported with security updates:

| Version | Supported | Notes |
| :--- | :--- | :--- |
| `1.0.x` | Yes | Active release |
| `< 1.0.0` | No | Legacy coursework releases (unsupported) |

---

## Reporting a Vulnerability

We take the security of this application seriously. If you discover a security vulnerability, please follow these steps:

1. **Do NOT open a public issue** on GitHub.
2. Send a detailed description of the vulnerability to the project maintainer via email: `saad.mughal@example.com` (or submit a private security advisory on GitHub).
3. Include the following details in your report:
   * Type of issue (e.g., SQL injection, unauthorized endpoint access, secrets leak)
   * Step-by-step instructions to reproduce the issue
   * Proof-of-concept payload or code snippet
   * Potential impact of the vulnerability

---

## Security Practices

This project implements the following security controls:
* **Stateless Security Filter Chain**: Configured via Spring Security (`SecurityConfig.java`).
* **Externalized Secrets**: Secrets and database credentials are removed from version control and parameterized via environment variables (`.env.example`).
* **Input Validation**: Strict request body validation using Jakarta Bean Validation (`@Valid`, `@NotNull`, `@Email`, `@Positive`).
* **Dependency Auditing**: Maven dependencies are maintained on stable, vulnerability-free releases.
