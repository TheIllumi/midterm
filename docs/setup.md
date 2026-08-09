# Setup & Installation Guide

This document provides complete instructions for configuring, building, running, and troubleshooting the **Expense Tracker REST API** across different deployment environments.

---

## 1. System Requirements

| Prerequisite | Minimum Version | Recommended | Notes |
| :--- | :--- | :--- | :--- |
| **Java JDK** | Java 17 | Java 17 LTS (OpenJDK / Temurin) | Ensure `JAVA_HOME` is set in environment |
| **Build Tool** | Maven 3.8+ | Included Maven Wrapper (`./mvnw`) | No manual Maven install required |
| **Database (Optional)** | H2 (Built-in) | MySQL 8.0+ | H2 active by default for zero-setup execution |
| **OS** | Linux / macOS / Windows | Any 64-bit OS | Tested on Windows 11 and Linux |

---

## 2. Environment Configuration (`.env`)

Secrets and environment-specific parameters are externalized using system environment variables or a local `.env` configuration file.

Template file: [`.env.example`](file:///d:/GitHub/midterm/.env.example)

### Key Environment Variables

| Variable | Default Value | Description |
| :--- | :--- | :--- |
| `SPRING_PROFILES_ACTIVE` | `h2` | Active Spring profile (`h2` or `mysql`) |
| `SERVER_PORT` | `8080` | Port number on which the API listens |
| `DB_URL` | `jdbc:mysql://localhost:3306/expense_tracker_db?createDatabaseIfNotExist=true` | JDBC connection string (MySQL profile) |
| `DB_USERNAME` | `root` | Database user name (MySQL profile) |
| `DB_PASSWORD` | *(Empty)* | Database password (MySQL profile) |

---

## 3. Quickstart (Default H2 Profile)

The default configuration uses an in-memory **H2 database** requiring **zero external setup**.

### Step 1: Clone Repository
```bash
git clone https://github.com/sedmugen/expense-tracker-api.git
cd expense-tracker-api
```

### Step 2: Build & Run Tests
```bash
# On Linux / macOS
./mvnw clean test

# On Windows (PowerShell)
.\mvnw.cmd clean test
```

### Step 3: Launch Application
```bash
# On Linux / macOS
./mvnw spring-boot:run

# On Windows (PowerShell)
.\mvnw.cmd spring-boot:run
```

### Step 4: Verify Application Health
* **Swagger UI**: Access `http://localhost:8080/swagger-ui.html`
* **H2 Database Console**: Access `http://localhost:8080/h2-console`
  * **JDBC URL**: `jdbc:h2:mem:expensetrackerdb`
  * **Username**: `sa`
  * **Password**: *(Leave empty)*

---

## 4. Running with MySQL Profile

To run against a local or remote MySQL 8.x database:

### Step 1: Prepare MySQL Database
Ensure MySQL Server 8.0+ is running locally on port 3306. You do not need to create the database manually if `createDatabaseIfNotExist=true` is present in the connection string.

### Step 2: Set Environment Variables
```bash
# On Linux / macOS
export SPRING_PROFILES_ACTIVE=mysql
export DB_URL="jdbc:mysql://localhost:3306/expense_tracker_db?createDatabaseIfNotExist=true"
export DB_USERNAME="root"
export DB_PASSWORD="your_secure_password"

# On Windows (PowerShell)
$env:SPRING_PROFILES_ACTIVE="mysql"
$env:DB_URL="jdbc:mysql://localhost:3306/expense_tracker_db?createDatabaseIfNotExist=true"
$env:DB_USERNAME="root"
$env:DB_PASSWORD="your_secure_password"
```

### Step 3: Start Application with MySQL
```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=mysql
```

---

## 5. Troubleshooting

### Issue: `JAVA_HOME` is not defined correctly
* **Cause**: Maven Wrapper cannot locate Java 17 executable in system path.
* **Fix**: Set `JAVA_HOME` pointing to your JDK 17 directory:
  ```powershell
  $env:JAVA_HOME="C:\Program Files\Java\jdk-17"
  ```

### Issue: Access Denied for User `root` (MySQL)
* **Cause**: Incorrect MySQL credentials specified in environment.
* **Fix**: Check `DB_USERNAME` and `DB_PASSWORD` variables, or test connection using `mysql -u root -p`.

### Issue: Port 8080 Already in Use
* **Fix**: Override server port via environment variable:
  ```bash
  export SERVER_PORT=9090
  ./mvnw spring-boot:run
  ```
