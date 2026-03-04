Employee Management System API:

A secure RESTful backend application built using Spring Boot to manage employee records.
The system implements JWT-based authentication, role-based authorization, input validation, and standardized HTTP responses for robust API design.

Tech Stack:

Java.
Spring Boot.
Spring Security.
JWT Authentication.
MySQL.
JPA / Hibernate.
Bean Validation (JSR-380).
Maven.

Features:

User registration and login using JWT-based authentication.
Role-based authorization (ADMIN / USER).
CRUD operations for employee management.
Password encryption using BCrypt.
Layered architecture (Controller → Service → Repository).
Bean Validation and global exception handling.
Database constraints to ensure data integrity.

Database Design:
Users:
id (Primary Key, Auto Increment)
username (Unique, Not Null)
password (Encrypted, Not Null)
role (Not Null)

Employees:

id (Primary Key, Auto Increment)
name (Validated)
email (Validated format)
salary (Not Null)
Applied database constraints to ensure data integrity.

API Endpoints:

Authentication:
POST /api/auth/register
POST /api/auth/login

Employee:

GET /api/employees
GET /api/employees/{id}
POST /api/employees
PUT /api/employees/{id}
DELETE /api/employees/{id}
All endpoints return appropriate HTTP status codes (200, 201, 400, 401, 404, etc.).
