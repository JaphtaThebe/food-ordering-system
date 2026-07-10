## Part 4 : Project and investigation.

### 1. What is Spring Boot?
-Spring Boot is a Java framework used to create standalone applications, Rest APIs, Enterprise applications and microservice without writing a lot of configurations.

### 2. What is Maven?
-is a build automation and dependency management tool that manages dependencies, plugins, build process and packaging.

### 3. What is the purpose of pom.xml file?
-is the main configuration file in a Maven project that stores project information, dependencies, plugins, and build settings that Maven uses to manage the application.

### 4. What is the purpose of application.properties file?
-is used to configure a Spring Boot application and stores settings such as the server port, database connection details and other application properties.

### 5. What does @SpringBootApplication do?
-is an annotation that marks the main class of a Spring Boot application, it enables autoconfiguration, component scanning and allows the application to start correctly.

### 6. Why do developers use dependency management tools such as Maven?
-to save time by automatically downloading and updating required libraries and also ensuring that every developer on a project uses the same versions of dependencies.

### 7. What is a REST API?
-is a way for applications to communicate over HTTP and allows clients to send requests and receive responses in JSON format.

### 8. What is JSON?
-is a lightweight format used to exchange data between applications, it is easy for both humans and computers to read and write.

### 9. What is Dependency Injection?
-is a design principle where Spring creates and provides the objects that a class needs instead of the class creating them itself, this makes applications easier to maintain and test.

## Part 5 : Package Structure

### 1 - Controller
-Contains classes that receive HTTP requests from users and return responses.

### 2 - Service
-Contains the business logic of the application and processes data before sending it to the controller or repository.

### 3 - Repository
-Contains interfaces that communicate with the database using Spring Data JPA.

### 4 - Entity
-Contains Java classes that represent database tables.

### 5 - dto
-Contains Data Transfer Objects used to transfer data between different layers of the application.

### 6 - Config
-Contains configuration classes and application settings.

### 7 - Exception
Contains custom exception classes and error handling logic.

## Endpoints

| Method | Endpoint | Description |
|---------|----------|-------------|
| GET | /api/categories | Get all categories |
| GET | /api/categories/{id} | Get category by ID |
| POST | /api/categories | Create category |
| PUT | /api/categories/{id} | Update category |
| DELETE | /api/categories/{id} | Delete category |
| GET | /api/menu | Get all menu items |
| GET | /api/menu/{id} | Get menu item |
| POST | /api/menu | Create menu item |
| PUT | /api/menu/{id} | Update menu item |
| DELETE | /api/menu/{id} | Delete menu item |



## Project Structure

-controller - Handles HTTP requests
-service - Contains business logic
-repository - Communicates with the database
-entity - Represents database tables
-dto - Transfers data between layers
-config - Application configuration
-exception - Custom exceptions

## API Response Format

All API endpoints return a standard response format.

Example:

```json
{
  "statusCode": 200,
  "message": "Category retrieved successfully",
  "data": {
    "id": 1,
    "name": "Fast Food"
  },
  "timestamp": "2026-06-20T10:30:15"
}
```
# Food Ordering System API

A RESTful Food Ordering System built using Spring Boot, Spring Security, JWT Authentication, Spring Data JPA, Hibernate and MySQL.

---

# Technologies Used

- Java 21
- Spring Boot 3
- Spring Security
- JWT Authentication
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Lombok
- Postman

---

# Authentication Endpoints

| Method | Endpoint | Access |
|---------|----------|--------|
| POST | /api/auth/register | Public |
| POST | /api/auth/login | Public |

---

# Category Endpoints

| Method | Endpoint | Access |
|---------|----------|--------|
| GET | /api/categories | Public |
| GET | /api/categories/{id} | Public |
| POST | /api/categories | ADMIN |
| PUT | /api/categories/{id} | ADMIN |
| DELETE | /api/categories/{id} | ADMIN |

---

# Menu Endpoints

| Method | Endpoint | Access |
|---------|----------|--------|
| GET | /api/menu | Public |
| GET | /api/menu/{id} | Public |
| POST | /api/menu | ADMIN |
| PUT | /api/menu/{id} | ADMIN |
| DELETE | /api/menu/{id} | ADMIN |

---

# Security Rules

## Public Endpoints

- POST /api/auth/register
- POST /api/auth/login
- GET /api/categories/**
- GET /api/menu/**
- GET /api/reviews/**

---

## ADMIN Only

- POST /api/categories/**
- PUT /api/categories/**
- DELETE /api/categories/**
- POST /api/menu/**
- PUT /api/menu/**
- DELETE /api/menu/**

---

## Authenticated Users

All remaining endpoints require authentication.

---

# Promoting a User to ADMIN

Run the following SQL in MySQL Workbench after the user has registered.

```sql
INSERT INTO users_roles (user_id, role_id)
VALUES (1, 1);
```

Where:

- user_id = the user's ID
- role_id = ADMIN role ID

---

# How to Authenticate in Postman

1. Login using:

```
POST /api/auth/login
```

2. Copy the JWT token returned.

3. Save it as a Postman Environment Variable named:

```
authToken
```

4. At Collection level select:

```
Authorization
```

Type:

```
Bearer Token
```

Token:

```
{{authToken}}
```

All secured requests will automatically use the token.

---

# Features

- User Registration
- User Login
- BCrypt Password Encryption
- JWT Authentication
- Role Based Authorization
- Category CRUD
- Menu CRUD
- Pagination
- Sorting
- Searching
- Category Filtering
- Global Exception Handling
- Custom JSON Error Responses

---

# Running the Project

Clone the repository.

```
git clone <repository-url>
```

Navigate into the project.

```
cd food-ordering-system
```

Run the application.

```
mvn spring-boot:run
```

The application starts on:

```
http://localhost:8085
```