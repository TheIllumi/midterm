# Contributing to Expense Tracker API

Thank you for your interest in contributing to the Expense Tracker REST API project!

## Development Workflow

1. **Fork & Clone** the repository:
   ```bash
   git clone https://github.com/sedmugen/expense-tracker-api.git
   ```
2. **Create a Feature Branch** using Conventional Commit categories:
   ```bash
   git checkout -b feature/add-expense-analytics
   # Categories: feature/, bugfix/, refactor/, docs/, test/, chore/
   ```
3. **Coding Standards**:
   * Follow standard Java & Spring Boot coding conventions.
   * Ensure constructor injection is used for dependencies.
   * Include Bean Validation annotations on all new request DTOs.
   * Maintain unit test coverage for new service methods.
4. **Commit Conventions**:
   Follow [Conventional Commits](https://www.conventionalcommits.org/):
   ```
   feat(expense): add date range query endpoint
   fix(member): handle duplicate email gracefully
   ```
5. **Run Tests**:
   ```bash
   ./mvnw test
   ```
6. **Submit a Pull Request**:
   Push your branch and open a Pull Request against `master` with a clear summary of changes.
