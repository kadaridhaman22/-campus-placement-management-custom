# 🚀 SmartHire — Job Portal Backend API

A production-grade **Job Portal REST API** built with Spring Boot — similar to Naukri.com / LinkedIn backend.

## 🛠️ Tech Stack

| Technology | Purpose |
|-----------|---------|
| Java 17 | Programming Language |
| Spring Boot 3.2 | Backend Framework |
| Spring Security | Authentication & Authorization |
| JWT | Token-based Auth |
| Spring Data JPA | Database ORM |
| MySQL | Database |
| Lombok | Reduce Boilerplate Code |
| Maven | Build Tool |

---

## 📦 Features

- ✅ **JWT Authentication** — Register & Login with token
- ✅ **Role-Based Access** — CANDIDATE and RECRUITER roles
- ✅ **Job Management** — Post, Update, Delete, View jobs
- ✅ **Job Search** — Search with keyword, location, type, experience filters
- ✅ **Pagination & Sorting** — Handle large data efficiently
- ✅ **Job Applications** — Apply, Withdraw, Track status
- ✅ **Application Status** — APPLIED → REVIEWED → SHORTLISTED → HIRED/REJECTED
- ✅ **Profile Management** — Update user profile
- ✅ **Exception Handling** — Clean JSON error responses
- ✅ **Validation** — Input validation on all endpoints

---

## ⚙️ Setup & Installation

### Prerequisites
- Java 17+
- MySQL 8+
- Maven 3.9+

### Step 1 — Clone the Repository
```bash
git clone https://github.com/ParasPKP/smarthire-backend.git
cd smarthire-backend
```

### Step 2 — Create MySQL Database
```sql
CREATE DATABASE smarthire_db;
```

### Step 3 — Configure application.properties
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/smarthire_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
jwt.secret=SmartHireSecretKey2024VeryLongSecretKeyForJWTTokenGeneration
jwt.expiration=86400000
```

### Step 4 — Run the Application
```bash
mvn spring-boot:run
```

App starts on: **http://localhost:8080**

---

## 📡 API Endpoints

### 🔐 Auth APIs (Public)
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/register` | Register new user |
| POST | `/api/auth/login` | Login and get JWT token |

### 💼 Job APIs
| Method | Endpoint | Auth | Description |
|--------|----------|------|-------------|
| GET | `/api/jobs/all` | Public | Get all jobs (paginated) |
| GET | `/api/jobs/search` | Public | Search + filter jobs |
| GET | `/api/jobs/{id}` | Public | Get job by ID |
| POST | `/api/jobs/post` | Recruiter | Post a new job |
| PUT | `/api/jobs/{id}` | Recruiter | Update job |
| DELETE | `/api/jobs/{id}` | Recruiter | Delete job |
| GET | `/api/jobs/my-jobs` | Recruiter | Get my posted jobs |

### 📝 Application APIs
| Method | Endpoint | Auth | Description |
|--------|----------|------|-------------|
| POST | `/api/applications/apply` | Candidate | Apply for a job |
| GET | `/api/applications/my-applications` | Candidate | Get my applications |
| DELETE | `/api/applications/{id}/withdraw` | Candidate | Withdraw application |
| GET | `/api/applications/job/{jobId}` | Recruiter | Get applicants for job |
| PUT | `/api/applications/{id}/status` | Recruiter | Update application status |

### 👤 User APIs
| Method | Endpoint | Auth | Description |
|--------|----------|------|-------------|
| GET | `/api/users/profile` | Any | Get my profile |
| PUT | `/api/users/profile` | Any | Update my profile |

---

## 🧪 Testing with Postman

### 1. Register as Candidate
```json
POST /api/auth/register
{
    "name": "Paras Sharma",
    "email": "paras@gmail.com",
    "password": "password123",
    "role": "CANDIDATE",
    "phone": "987654XXXX",
    "location": "Nagpur"
}
```

### 2. Register as Recruiter
```json
POST /api/auth/register
{
    "name": "HR Manager",
    "email": "hr@techcorp.com",
    "password": "password123",
    "role": "RECRUITER",
    "location": "Mumbai"
}
```

### 3. Login
```json
POST /api/auth/login
{
    "email": "paras@gmail.com",
    "password": "password123"
}
```
Response includes JWT token — use it in all other requests!

### 4. Add Token to Postman Headers
```
Authorization: Bearer YOUR_JWT_TOKEN_HERE
```

### 5. Post a Job (Recruiter)
```json
POST /api/jobs/post
{
    "title": "Java Backend Developer",
    "company": "TechCorp India",
    "location": "Mumbai",
    "description": "We need a Java Spring Boot developer",
    "requiredSkills": "Java, Spring Boot, MySQL",
    "salaryMin": 600000,
    "salaryMax": 1000000,
    "jobType": "FULL_TIME",
    "experienceLevel": "FRESHER"
}
```

### 6. Search Jobs (Public)
```
GET /api/jobs/search?keyword=java&location=Mumbai&jobType=FULL_TIME&experienceLevel=FRESHER&page=0&size=10
```

### 7. Apply for Job (Candidate)
```json
POST /api/applications/apply
{
    "jobId": 1,
    "coverLetter": "I am excited to apply for this position. I have strong Java skills."
}
```

---

## 🗄️ Database Schema

```
users                    jobs                     applications
──────────────           ──────────────────       ──────────────────
id (PK)                  id (PK)                  id (PK)
name                     title                    job_id (FK)
email (unique)           company                  candidate_id (FK)
password                 location                 status
role (CANDIDATE/         description              cover_letter
      RECRUITER)         required_skills          applied_at
phone                    salary_min
location                 salary_max
bio                      job_type
skills                   experience_level
resume_url               is_active
created_at               posted_at
                         recruiter_id (FK)
```

---

## 🔒 Security

- Passwords encrypted with **BCrypt**
- JWT tokens expire in **24 hours**
- Role-based access control (CANDIDATE vs RECRUITER)
- Stateless session (no cookies)

---

## 👨‍💻 Author

**Paras** — Final Year CS Student
- GitHub: [@ParasPKP](https://github.com/ParasPKP)
- LinkedIn: [Your LinkedIn](https://www.linkedin.com/in/paras-parshuramkar-b8237b315/)

---

## 📄 License
MIT License
