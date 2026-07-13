<div align="center">

# 🎵 Music Events API

**A professional REST API for managing music events, artists, bands, venues and contracts.**

*Built with Java 21 and Spring Boot 3 — inspired by 10+ years of experience in the music industry.*

---

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.3.5-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-Compose-2496ED?style=for-the-badge&logo=docker&logoColor=white)
![JWT](https://img.shields.io/badge/JWT-Auth-000000?style=for-the-badge&logo=jsonwebtokens&logoColor=white)
![Swagger](https://img.shields.io/badge/Swagger-OpenAPI_3-85EA2D?style=for-the-badge&logo=swagger&logoColor=black)

</div>

---

## 📋 Table of Contents

- [About the Project](#-about-the-project)
- [Features](#-features)
- [Tech Stack](#-tech-stack)
- [Architecture](#-architecture)
- [Getting Started](#-getting-started)
- [Running with Docker](#-running-with-docker)
- [API Endpoints](#-api-endpoints)
- [Authentication](#-authentication)
- [Project Structure](#-project-structure)
- [Running Tests](#-running-tests)
- [Author](#-author)

---

## 🎯 About the Project

Music Events API is a complete backend system for music event production management. The domain was designed based on real-world experience in the music industry, covering the full lifecycle from artist booking to contract and payment tracking.

This project was built as a **portfolio piece** to demonstrate professional-level backend development practices with Java and Spring Boot.

**Real-world domain modeled:**
- A **Producer** creates and manages **Events** at a **Venue**
- **Artists** and **Bands** are booked through **Contracts**
- Each **Contract** tracks **Payments** with status control
- All access is secured through **JWT authentication** with **role-based authorization**

---

## ✅ Features

- [x] JWT Authentication (register + login)
- [x] Role-based access control (ADMIN / USER)
- [x] Full CRUD for Artists with pagination, search and sorting
- [x] Soft delete (records are deactivated, never physically removed)
- [x] Global Exception Handler with standardized error responses
- [x] Bean Validation on all request payloads
- [x] Swagger / OpenAPI 3 documentation with JWT support
- [x] Spring Actuator health endpoint
- [x] Multi-stage Docker build with non-root user
- [x] Docker Compose with MySQL 8 and health check
- [x] Unit tests with JUnit 5 + Mockito + AssertJ
- [x] Multi-environment configuration (dev / prod)
- [ ] Band, Venue, Event, Contract and Payment CRUD *(in progress)*
- [ ] Integration tests with Testcontainers *(planned)*
- [ ] CI/CD with GitHub Actions *(planned)*

---

## 🛠️ Tech Stack

| Category | Technology |
|---|---|
| Language | Java 21 |
| Framework | Spring Boot 3.3.5 |
| Security | Spring Security 6 + JWT (JJWT 0.12.6) |
| Persistence | Spring Data JPA + Hibernate |
| Database | MySQL 8.0 |
| Validation | Jakarta Bean Validation |
| Documentation | SpringDoc OpenAPI 3 (Swagger UI) |
| Build | Maven 3.9 |
| Containerization | Docker + Docker Compose |
| Testing | JUnit 5 + Mockito + AssertJ |
| Utilities | Lombok |
| Monitoring | Spring Actuator |

---

## 🏗️ Architecture

This project follows a **Layered Architecture** with clear separation of responsibilities:

```
┌─────────────────────────────────────────────┐
│           PRESENTATION LAYER                │
│   Controllers (REST) · DTOs · Validators    │
├─────────────────────────────────────────────┤
│             SERVICE LAYER                   │
│   Business Rules · Use Cases · Transactions │
├─────────────────────────────────────────────┤
│            PERSISTENCE LAYER                │
│   Repositories (Spring Data JPA) · Entities │
├─────────────────────────────────────────────┤
│          INFRASTRUCTURE LAYER               │
│   MySQL · JWT Filter · Config · Exceptions  │
└─────────────────────────────────────────────┘
```

**Request flow:**
```
Client → JWT Filter → Controller → Service → Repository → MySQL
                                      ↓
                                  Mapper
                                      ↓
                          ApiResponse<DTO> → Client
```

**Key patterns applied:**
- **DTO Pattern** — Entities are never exposed directly to the client
- **Repository Pattern** — Data access is fully abstracted
- **Service Layer** — All business rules live here, never in controllers
- **Global Exception Handler** — Single place for all error responses
- **Soft Delete** — Records are deactivated, never physically deleted

---

## 🚀 Getting Started

### Prerequisites

- Java 21+
- Maven 3.9+
- MySQL 8.0+ (or Docker)
- Git

### Running locally

**1. Clone the repository**
```bash
git clone https://github.com/marleylima/music-event-api.git
cd music-event-api
```

**2. Create the database**
```sql
CREATE DATABASE music_events_db;
```

**3. Configure environment variables**

Create an `application-dev.yml` or set the following environment variables:
```bash
export DB_USERNAME=root
export DB_PASSWORD=your_password
export JWT_SECRET=your-secret-key-with-at-least-32-characters
```

**4. Run the application**
```bash
mvn spring-boot:run
```

**5. Access the API**
- API: `http://localhost:8080`
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- Health check: `http://localhost:8080/actuator/health`

---

## 🐳 Running with Docker

The easiest way to run the full stack (API + MySQL) with a single command.

**1. Clone the repository**
```bash
git clone https://github.com/marleylima/music-event-api.git
cd music-event-api
```

**2. Create your environment file**
```bash
cp .env.example .env
```

**3. Start all services**
```bash
docker-compose up --build
```

Docker Compose will:
1. Pull MySQL 8.0 and wait for it to be healthy
2. Build the API image (multi-stage build)
3. Start the API connected to MySQL
4. Create all database tables automatically

**4. Access the API**
- Swagger UI: `http://localhost:8080/swagger-ui.html`

**Stop all services**
```bash
docker-compose down

# To also remove database volume (reset data)
docker-compose down -v
```

---

## 📡 API Endpoints

All endpoints are prefixed with `/api/v1`.

### Authentication (public)

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/v1/auth/register` | Register a new user account |
| `POST` | `/api/v1/auth/login` | Authenticate and receive JWT token |

### Artists (requires authentication)

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/v1/artists` | Create a new artist |
| `GET` | `/api/v1/artists` | List all artists (paginated) |
| `GET` | `/api/v1/artists?search=rock` | Search by name, stage name or genre |
| `GET` | `/api/v1/artists/{id}` | Find artist by ID |
| `PUT` | `/api/v1/artists/{id}` | Update artist |
| `DELETE` | `/api/v1/artists/{id}` | Soft delete artist |

**Pagination and sorting parameters:**
```
?page=0&size=10&sort=name,asc
?page=1&size=20&sort=genre,desc
```

### Standardized response format

**Success:**
```json
{
  "success": true,
  "message": "Artist created successfully",
  "data": {
    "id": 1,
    "name": "Carlos Santana",
    "stageName": "Santana",
    "genre": "Rock",
    "feePerShow": 5000.00,
    "active": true,
    "createdAt": "2026-07-13T10:00:00"
  },
  "timestamp": "2026-07-13T10:00:00"
}
```

**Error:**
```json
{
  "success": false,
  "message": "Artist not found with id: 42",
  "timestamp": "2026-07-13T10:00:00",
  "path": "/api/v1/artists/42"
}
```

**Validation error (422):**
```json
{
  "success": false,
  "message": "Validation failed",
  "errors": [
    "Name is required",
    "Email must be a valid address"
  ],
  "timestamp": "2026-07-13T10:00:00",
  "path": "/api/v1/artists"
}
```

---

## 🔐 Authentication

This API uses **JWT (JSON Web Token)** for stateless authentication.

### Step 1 — Register
```bash
curl -X POST http://localhost:8080/api/v1/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Marley Lima",
    "email": "marley@example.com",
    "password": "senha123"
  }'
```

### Step 2 — Login (get your token)
```bash
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "marley@example.com",
    "password": "senha123"
  }'
```

Response:
```json
{
  "success": true,
  "message": "Login successful",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiJ9...",
    "name": "Marley Lima",
    "email": "marley@example.com",
    "role": "USER"
  }
}
```

### Step 3 — Use the token
```bash
curl -X GET http://localhost:8080/api/v1/artists \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiJ9..."
```

**In Swagger UI:** Click the 🔒 **Authorize** button and paste your token.

---

## 📁 Project Structure

```
src/main/java/com/musicevents/api/
│
├── MusicEventApiApplication.java      # Entry point
│
├── config/
│   └── OpenApiConfig.java             # Swagger configuration
│
├── controller/v1/
│   ├── AuthController.java            # POST /auth/register, /auth/login
│   └── ArtistController.java          # CRUD /artists
│
├── dto/
│   ├── request/                       # What the API receives
│   │   ├── ArtistRequest.java
│   │   ├── RegisterRequest.java
│   │   └── LoginRequest.java
│   └── response/                      # What the API returns
│       ├── ArtistResponse.java
│       └── AuthResponse.java
│
├── entity/
│   ├── Artist.java
│   ├── User.java
│   └── Role.java
│
├── exception/
│   ├── GlobalExceptionHandler.java    # Handles all exceptions
│   ├── ResourceNotFoundException.java # 404
│   └── BusinessException.java        # 400
│
├── mapper/
│   └── ArtistMapper.java             # Entity ↔ DTO conversion
│
├── repository/
│   ├── ArtistRepository.java
│   └── UserRepository.java
│
├── security/
│   ├── SecurityConfig.java           # Spring Security + JWT filter chain
│   ├── JwtService.java               # Token generation and validation
│   ├── JwtAuthenticationFilter.java  # Intercepts every request
│   └── UserDetailsServiceImpl.java   # Loads user from database
│
├── service/
│   ├── ArtistService.java            # Interface (Dependency Inversion)
│   ├── AuthService.java
│   └── impl/
│       ├── ArtistServiceImpl.java    # Business logic
│       └── AuthServiceImpl.java
│
└── utils/
    └── ApiResponse.java              # Standard response wrapper
```

---

## 🧪 Running Tests

```bash
# Run all tests
mvn test

# Run only unit tests (no database required)
mvn test -Dtest=ArtistServiceImplTest

# Run with coverage report
mvn verify
```

**Test coverage for ArtistServiceImpl:**

| Scenario | Status |
|---|---|
| Create artist successfully | ✅ |
| Create with duplicate email throws BusinessException | ✅ |
| Find by ID — found | ✅ |
| Find by ID — not found throws ResourceNotFoundException | ✅ |
| List all paginated | ✅ |
| List returns empty page | ✅ |
| Update successfully | ✅ |
| Update with taken email throws BusinessException | ✅ |
| Soft delete sets active = false | ✅ |
| Delete not found throws ResourceNotFoundException | ✅ |

---

## 👤 Author

**Marley Lima**

[![GitHub](https://img.shields.io/badge/GitHub-marleylima-181717?style=for-the-badge&logo=github)](https://github.com/marleylima)

---

<div align="center">

*Built with passion for music and clean code* 🎸

</div>
