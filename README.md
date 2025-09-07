# Project---Grain-Silo-Inventory-management-APi

Grain Silo Inventory Management API is a ...
A secure, production-ready RESTful API for managing an agricultural commodity inventory system. This project is built with Spring Boot and demonstrates a robust backend architecture with role-based access control, transactional business logic, and a clear separation of concerns.

This API mirrors a core business problem in the supply chain and agriculture industry, focusing on the management and tracking of grain inventory across multiple storage silos. It serves as a comprehensive demonstration of backend development principles and practices.

# ✨ Features
Secure Authentication: Endpoints are secured using Spring Security and JSON Web Tokens (JWT), ensuring that only authenticated users can access the API.

Role-Based Access Control (RBAC): Differentiated user roles (ADMIN, OPERATOR) with granular permissions for specific API endpoints, enforced using method-level security (@PreAuthorize).

Transactional Business Logic: Ensures data integrity for all inventory operations. The system validates transactions to prevent silo over-capacity and ensures sufficient stock is available for shipments.

Comprehensive API Endpoints: Full functionality for managing silos, grains, and transactions.

Global Exception Handling: Provides consistent, well-structured JSON error responses for all API requests, improving the client experience.

Input Validation: Protects against invalid data at the controller level using Jakarta Bean Validation (@Valid).

# 🛠️ Tech Stack
Category      Technology

Backend       Java 17, Spring Boot 3.x

Security      Spring Security 6, JSON Web Tokens (JWT)

Database      MySQL

Data Access   Spring Data JPA / Hibernate

Build Tool    Apache Maven

API Testing   Postman

Utilities     Lombok

# 🚀 Getting Started

Prerequisites
Java JDK 17 or newer

Apache Maven

MySQL Server

Postman (or another API client)

# Installation & Setup
Clone the repository:

cd inventory-api

Configure the database:

Open your MySQL client and run: CREATE DATABASE silo_db;

Navigate to src/main/resources/application.properties.

Update the spring.datasource.password with your personal MySQL password.

Update the jwt.secret.key with a long, private, Base64-friendly string.

Build and run the application:

# Build the project using the Maven wrapper
./mvnw clean install

# Run the application
java -jar target/inventory-api-*.jar

The application will start on http://localhost:8080.

# 🧪 API Usage with Postman
The base URL for all endpoints is http://localhost:8080. All protected endpoints require a Bearer Token in the Authorization header.

Step 1: Register Users
First, register an ADMIN and an OPERATOR user.

Request: POST /api/v1/auth/register

Body for Admin:

{
    "username": "admin_user",
    "password": "password123",
    "roles": ["ROLE_ADMIN"]
}

Body for Operator:

{
    "username": "operator_user",
    "password": "password456",
    "roles": ["ROLE_OPERATOR"]
}

Step 2: Login and Get Tokens
Log in with each user to get their JWT token for subsequent requests.

Request: POST /api/v1/auth/login

Body:

{
    "username": "admin_user",
    "password": "password123"
}

# 🔀 API Endpoints
The base URL for all endpoints is http://localhost:8080. All protected endpoints require a Bearer Token in the Authorization header.

Authentication
Method	Endpoint	Description
POST	/api/v1/auth/register	Register a new user (ADMIN or OPERATOR).
POST	/api/v1/auth/login	Log in to receive a JWT token.

Silo Management
Method	Endpoint	Required Role	Description
POST	/api/v1/silos	ADMIN	Create a new silo.
GET	/api/v1/silos	ADMIN	Get a list of all silos.

Grain Management
Method	Endpoint	Required Role	Description
POST	/api/v1/grains	ADMIN	Create a new grain type.
GET	/api/v1/grains	ADMIN	Get a list of all grain types.

Transactions & Inventory
Method	Endpoint	Required Role	Description
POST	/api/v1/transactions/receive	OPERATOR	Record a new grain delivery to a silo.
POST	/api/v1/transactions/ship	OPERATOR	Record a new grain shipment from a silo.
GET	/api/v1/silos/{siloId}/inventory	ADMIN or OPERATOR	Get an inventory report for a specific silo.
