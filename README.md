# SmartHire Backend API

A Spring Boot REST API for a job portal. The codebase includes candidate and recruiter roles, JWT authentication, job listings, job search and application tracking.

> **Attribution:** This repository is a fork of [ParasPKP/smarthire-backend](https://github.com/ParasPKP/smarthire-backend). The upstream author and original MIT-licensed project are credited here; this fork should not be presented as an independently built project.

## Features in the codebase

- User registration and login
- JWT-based authentication
- Candidate and recruiter roles
- Job creation, editing, listing and search
- Job applications and status updates
- Profile management
- Request validation and structured error responses

## Tech stack

Java 17, Spring Boot 3.2, Spring Security, Spring Data JPA, MySQL, JWT and Maven.

## Configuration

The application reads database credentials and the JWT signing key from environment variables:

- `DB_USERNAME`
- `DB_PASSWORD`
- `JWT_SECRET`

Use a strong, unique JWT secret and do not commit credentials to Git.

## Run locally

Requirements: JDK 17, Maven and MySQL 8+.

Create a MySQL database named `smarthire_db`, then set the environment variables before starting the application.

```bash
git clone https://github.com/kadaridhaman22/-campus-placement-management-custom.git
cd -- -campus-placement-management-custom
mvn clean test
mvn spring-boot:run
```

The API uses port `8080` by default.

## Main API routes

| Method | Endpoint | Access |
| --- | --- | --- |
| POST | `/api/auth/register` | Public |
| POST | `/api/auth/login` | Public |
| GET | `/api/jobs/all` | Public |
| GET | `/api/jobs/search` | Public |
| GET | `/api/jobs/{id}` | Public |
| POST | `/api/jobs/post` | Recruiter |
| PUT | `/api/jobs/{id}` | Recruiter |
| POST | `/api/applications/apply` | Candidate |
| GET | `/api/applications/my-applications` | Candidate |

Check the controller classes for the complete route list.
