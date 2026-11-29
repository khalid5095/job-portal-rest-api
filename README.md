# Job Portal REST API

A Job Portal REST API built using **Java, Spring Boot, Spring Security, Spring Data JPA, Hibernate, and MySQL**. This project provides RESTful endpoints to manage job postings and demonstrates user registration, password encryption, authentication, and authorization.

## Features

- Add new job postings.
- Retrieve all available job postings.
- Retrieve a specific job by its ID.
- Update existing job details.
- Delete job postings by ID.
- User registration.
- Password hashing using BCrypt.
- Authentication and authorization using Spring Security.
- Store job and user details in a MySQL database.
- Automatically generate IDs using JPA.

## Technologies Used

- **Java** – Programming language
- **Spring Boot** – Backend application framework
- **Spring Security ** – Authentication and authorization
- **Spring Data JPA** – Database operations
- **Hibernate** – ORM framework
- **BCrypt** – Password hashing
- **MySQL** – Relational database
- **Maven** – Dependency management
- **Postman** – API testing

## 📁 Project Structure

```text
JobApp/
└── src/
    └── main/
        ├── java/
        │   └── com/khalid/jobapp/
        │       ├── aop/
        │       ├── config/
        │       │   └── SecurityConfig.java
        │       ├── controller/
        │       │   ├── JobRestController.java
        │       │   └── UserController.java
        │       ├── model/
        │       │   ├── JobPost.java
        │       │   ├── User.java
        │       │   └── UserPrincipal.java
        │       ├── repository/
        │       │   ├── JobRepo.java
        │       │   └── UserRepository.java
        │       ├── service/
        │       │   ├── JobService.java
        │       │   ├── MyUserDetailsService.java
        │       │   └── UserRegisterService.java
        │       └── JobAppApplication.java
        │
        └── resources/
            ├── static/
            ├── templates/
            ├── application.properties
            └── application.properties.example
```

## 🔗 API Endpoints

### Job APIs

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/jobposts` | Get all job postings |
| GET | `/jobpost/{id}` | Get job by ID |
| POST | `/jobposts` | Add a new job |
| PUT | `/jobpost/{id}` | Update an existing job |
| DELETE | `/jobposts/{id}` | Delete a job by ID |

### User API

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/register` | Register a new user |

## Sample JSON

### Create Job

```json
{
  "postProfile": "Java Developer",
  "postDesc": "Looking for a Java Developer with Spring Boot knowledge",
  "reqExperience": 2,
  "postTechStack": [
    "Java",
    "Spring Boot",
    "Hibernate",
    "MySQL"
  ]
}
```

### Register User

```json
{
  "id": 1,
  "username": "xxx",
  "password": "xxx"
}
```

**Note:** Passwords are hashed using BCrypt before being stored in the database.

## How to Run the Project

1. Clone this repository:

   ```bash
   git clone https://github.com/khalid5095/job-portal-rest-api.git
   ```

2. Open the project in IntelliJ IDEA or your preferred IDE.

3. Create a MySQL database:

   ```sql
   CREATE DATABASE jobapp;
   ```

4. Configure your database credentials in `application.properties`.

5. Run the Spring Boot application.

6. Test the REST APIs using Postman.

## Learning Objectives

This project was developed to gain practical experience with:

- Building RESTful APIs using Spring Boot.
- Understanding Controller-Service-Repository architecture.
- Performing CRUD operations.
- Understanding ORM concepts using Hibernate and JPA.
- Connecting Spring Boot applications with MySQL.
- Implementing authentication and authorization using Spring Security.
- Understanding password hashing using BCrypt.
- Learning method-level security with `@PreAuthorize`.
- Understanding AOP concepts.
- Testing REST APIs using Postman.

## Author

**Khalid**

A Java and Spring Boot developer learning backend development by building practical projects.