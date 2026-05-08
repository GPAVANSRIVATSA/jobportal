# Job Portal Backend Application

A backend Job Portal application developed using Spring Boot, Spring Security, JWT Authentication, and MySQL.

This project provides secure REST APIs for user registration, authentication, and user management functionalities.

## Features

* User Registration API
* User Login API
* JWT Token Generation and Authentication
* Password Encryption using BCrypt
* Spring Security Integration
* MySQL Database Connectivity
* RESTful API Architecture
* Role-based User Structure
* Secure Authentication Workflow

## Technologies Used

* Java
* Spring Boot
* Spring Security
* JWT (JSON Web Token)
* MySQL
* Hibernate / JPA
* Maven

## Project Structure

The project is organized into different layers such as:

* Controller layer for handling REST APIs
* Repository layer for database operations
* Model layer for entity classes
* Config layer for JWT and Spring Security configuration
* DTO layer for API response handling

## API Endpoints

### Register User

```http id="q2nz8f"
POST /users/register
```

Request Body:

```json id="5uqx1k"
{
  "name": "Pavan",
  "email": "pavan@gmail.com",
  "password": "1234",
  "role": "USER"
}
```

---

### Login User

```http id="c7w0ms"
POST /users/login
```

Request Body:

```json id="e4v2pa"
{
  "email": "pavan@gmail.com",
  "password": "1234"
}
```

Response:

```text id="n8f4qy"
JWT Token
```

---

### Get All Users

```http id="h1p9ld"
GET /users
```

Authorization Header:

```text id="y5t3vm"
Bearer <JWT_TOKEN>
```

## Security Features

* JWT-based authentication
* Password hashing using BCryptPasswordEncoder
* Protected API endpoints using Spring Security
* Token-based authorization workflow

## Database

* MySQL database integration
* JPA/Hibernate ORM mapping
* Entity relationships handled using annotations

## How to Run the Project

1. Clone the repository
2. Open the project in IntelliJ IDEA
3. Configure MySQL database in application.properties
4. Run the Spring Boot application
5. Test APIs using Postman

## Author

Pavan
