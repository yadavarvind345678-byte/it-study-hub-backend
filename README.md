# 🎓 IT Study Hub — Backend

This repository contains the **backend REST API** of the IT Study Hub application.

The backend is developed using **Java and Spring Boot** and provides APIs for user authentication, subject management, file uploads, and database operations.

## 🚀 Features

* 👤 User Registration
* 🔐 User Login
* 🔑 JWT Authentication
* 🛡️ Spring Security
* 📚 Subject Management
* ➕ Add Subject
* 📖 Get All Subjects
* 🔍 Get Subject by ID
* 🗑️ Delete Subject
* 📄 Notes/PDF Upload
* 📝 PYQ/PDF Upload
* 🎥 Store Video URLs
* 🗄️ MySQL Database Integration
* 🔄 RESTful APIs

## 🛠️ Technologies Used

* Java
* Spring Boot
* Spring Security
* JWT
* Spring Data JPA
* Hibernate
* REST API
* MySQL
* Lombok
* Maven

## 🏗️ Backend Architecture

```text
Client / React Frontend
          ↓
       REST API
          ↓
     Controller
          ↓
       Service
          ↓
     Repository
          ↓
   Spring Data JPA
          ↓
      Hibernate
          ↓
       MySQL
```

## 📂 Project Structure

```text
src/main/java/
│
├── controller/
│   ├── SubjectController
│   └── UserController
│
├── entity/
│   ├── Subject
│   └── User
│
├── repository/
│   ├── SubjectRepository
│   └── UserRepository
│
├── service/
│
├── security/
│   ├── SecurityConfig
│   ├── JwtFilter
│   └── JwtUtil
│
└── Application.java
```

## 🗄️ Database

The project uses **MySQL** as the relational database.

Hibernate/JPA is used to communicate with the database.

Example configuration:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/it_study_hub
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
```

## 🔗 REST API Endpoints

### 👤 User APIs

#### Register User

```http
POST /api/UserRegistration
```

Used to register a new user.

#### Login

```http
POST /api/login
```

Used to authenticate the user and generate a JWT token.

---

### 📚 Subject APIs

#### Create Subject

```http
POST /api/subjects
```

Used by the admin to create a new subject.

#### Get All Subjects

```http
GET /api/subjects1
```

Returns all available subjects.

#### Get Subject by ID

```http
GET /api/subjects1/{id}
```

Returns details of a particular subject.

#### Delete Subject

```http
DELETE /api/subjects/{id}
```

Deletes a particular subject.

## 🔐 JWT Authentication

The backend uses **JWT-based authentication** with Spring Security.

Authentication flow:

```text
User Login
    ↓
Validate Credentials
    ↓
Generate JWT Token
    ↓
Send Token to Frontend
    ↓
Frontend Sends Token with Request
    ↓
JwtFilter Validates Token
    ↓
Allow / Reject Request
```

The custom `JwtFilter` extends `OncePerRequestFilter` and checks incoming requests for a valid JWT token.

## 📤 File Upload

The backend supports uploading files such as:

* Study Notes
* Previous Year Questions

Multipart requests are handled using Spring Boot's file-upload functionality.

## 🧪 Testing

The REST APIs can be tested using **Postman**.

Example:

```text
POST   /api/UserRegistration
POST   /api/login
GET    /api/subjects1
GET    /api/subjects1/{id}
POST   /api/subjects
DELETE /api/subjects/{id}
```

## ▶️ How to Run

### 1. Clone the repository

```bash
git clone <your-backend-repository-url>
```

### 2. Open the project

Open the project in **Eclipse or IntelliJ IDEA**.

### 3. Configure MySQL

Update your database credentials in:

```text
src/main/resources/application.properties
```

### 4. Run the application

Run the main Spring Boot application:

```text
Application.java
```

The backend will start and expose the REST APIs.

## 🔗 Frontend

This backend is designed to work with the **IT Study Hub React frontend**.

```text
React Frontend
      ↕
Spring Boot REST API
      ↕
    MySQL
```

## 🎯 Project Objective

The main objective of this backend is to provide secure and scalable REST APIs for the IT Study Hub platform, including **authentication, subject management, study-material handling, and database operations**.

## 👨‍💻 Developer

**Arvind Yadav**

Java Full Stack Developer

**Technologies:** Java | Spring Boot | Hibernate | JPA | MySQL | Spring Security | JWT | REST API
