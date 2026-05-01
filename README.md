# 📝 Task Manager Backend (Spring Boot + JWT)

A secure and scalable **Task Management REST API** built using Spring Boot.
It supports user authentication, role-based access control, and project/task management.

---

##  Features

*  **JWT Authentication**
*  **User Signup & Login**
*  **Role-Based Access Control (ADMIN / MEMBER)**
*  **Task & Project Management APIs**
*  **Spring Security Integration**
*  **PostgreSQL Database**
*  **CORS Enabled (Frontend Ready)**
*  **Global Exception Handling (Clean JSON Errors)**

---

##  Tech Stack

* **Backend:** Java, Spring Boot
* **Security:** Spring Security, JWT
* **Database:** PostgreSQL
* **ORM:** Spring Data JPA (Hibernate)
* **Build Tool:** Maven

---

##  Project Structure

```
com.taskmanager
│
├── config          # Security & app configuration
├── security        # JWT filter, util, auth entry point
├── exception       # Global exception handling
├── controller      # REST APIs
├── service         # Business logic
├── repository      # Database layer
├── model           # Entities (User, Role, Task, etc.)
```

---

##  Setup & Run

### 1️ Clone the repository

```
git clone <https://github.com/Rainandini/Team_TaskManager>
cd task-manager
```

### 2️ Configure Database

Update `application.properties`:

```
spring.datasource.url=jdbc:postgresql://localhost:5432/taskdb
spring.datasource.username=your_username
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
```

---

### 3️⃣ Run the application

```
mvn clean install
mvn spring-boot:run
```

---

##  API Base URL


http://localhost:8080


## 🔐 Authentication Flow

### 🧾 Signup

```
POST /api/auth/signup
```

### 🔑 Login

```
POST /api/auth/login
```

Response:

```
{
  "token": "your_jwt_token"
}


Authorization: Bearer <your_token>
```

---

##  Example Endpoints

| Method | Endpoint         | Access        |
| ------ | ---------------- | ------------- |
| POST   | /api/auth/signup | Public        |
| POST   | /api/auth/login  | Public        |
| GET    | /api/tasks       | Authenticated |
| POST   | /api/projects    | ADMIN         |
| DELETE | /api/users/{id}  | ADMIN         |

---

##  Security Highlights

* Stateless authentication using JWT
* Passwords encrypted with BCrypt
* Role-based authorization 
* Custom authentication filter
* Secure API endpoints

---

##  Error Handling

All errors return clean JSON responses:

## Testing

Use tools like:

* Postman
* Thunder Client

## Future Improvements

* Dashboard & Analytics
* Task deadlines & reminders
* File attachments
* Notifications
