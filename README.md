# 🌾 FaaS Platform (Farming-as-a-Service) Backend

A production-style backend system built using **Java & Spring Boot** that connects farmers with buyers through a secure and scalable agricultural marketplace architecture.

---

## 🚀 Project Overview

**FaaS (Farming-as-a-Service)** is a backend platform designed to simulate a real-world agricultural marketplace.

The platform allows:

* Users to register and authenticate securely
* Users to log in using JWT-based authentication
* Farmers to create and manage their agricultural products
* Buyers to browse available products
* Role-based access control using Spring Security
* Product ownership authorization to prevent users from modifying other users' products

The project follows a layered architecture inspired by real-world backend applications.

---

# 🏗️ Architecture

The project follows a **Layered Architecture** with clear separation of responsibilities:

```text
Client
  ↓
Controller
  ↓
Service
  ↓
Mapper
  ↓
Repository
  ↓
Database
```

### Controller Layer

Responsible for:

* Receiving HTTP requests
* Reading request data
* Reading authentication information
* Returning responses

Controllers do **not** contain business logic.

### Service Layer

Responsible for:

* Business logic
* Validation and authorization rules
* User lookup
* Product ownership checks
* Coordinating repositories and mappers

### Mapper Layer

Responsible for converting between:

```text
DTO ↔ Entity
```

This prevents JPA entities from being exposed directly through the API.

### Repository Layer

Responsible for database operations using Spring Data JPA.

### DTO Layer

Used to control the data entering and leaving the API.

Current product DTOs include:

* `ProductRequest`
* `ProductResponse`

### Model Layer

Contains JPA entities representing database tables.

Current main entities include:

* `User`
* `Product`

---

# 🔐 Authentication & Security

The application uses **Spring Security + JWT** with stateless authentication.

## Implemented Security Features

* User Registration
* User Login
* BCrypt password hashing
* JWT token generation
* JWT authentication filter
* Stateless authentication
* Role-based authorization
* Product ownership authorization
* Protected API endpoints

---

## 🔄 Authentication Flow

```text
Client
   ↓
POST /auth/login
   ↓
UserService
   ↓
Validate email & password
   ↓
BCrypt password verification
   ↓
Generate JWT
   ↓
Return JWT to client
```

For protected requests:

```text
Client
   ↓
Authorization: Bearer <JWT>
   ↓
JwtAuthenticationFilter
   ↓
Extract email from JWT
   ↓
Find user in database
   ↓
Create Authentication object
   ↓
SecurityContextHolder
   ↓
Controller
   ↓
Service
```

The JWT contains the user's email as its subject.

The authentication filter then uses that email to retrieve the user from the database and establish the authenticated security context.

---

# 👥 User Roles

The current system supports:

### FARMER

Farmers can:

* Create products
* View products
* View their own products
* Update their own products
* Delete their own products

### BUYER

Buyers can:

* Authenticate
* Access authenticated endpoints according to their permissions
* Browse available products

Role-based authorization is implemented using Spring Security.

Example:

```java
@PreAuthorize("hasRole('FARMER')")
```

---

# 🔒 Product Ownership Authorization

Role authorization and ownership authorization are treated as two separate security concerns.

For example:

```text
FARMER
  ↓
Can access product management endpoints
```

But a farmer cannot automatically modify every product.

The system also verifies:

```text
Authenticated User ID
        =
Product Owner ID
```

Therefore:

```text
Farmer A → Can modify Farmer A's product
Farmer B → Cannot modify Farmer A's product
Buyer    → Cannot modify farmer products
```

This provides an additional layer of authorization beyond role checking.

---

# 🛒 Product Module

The Product module is currently implemented.

## Product Fields

```text
id
name
description
price
quantity
owner
createdAt
```

Each product is associated with the user who created it.

---

## 📦 Product DTOs

### ProductRequest

Used when creating or updating a product.

```text
name
description
price
quantity
```

### ProductResponse

Used when returning product information to the client.

```text
id
name
description
price
quantity
ownerId
ownerName
createdAt
```

The API returns DTOs instead of exposing JPA entities directly.

---

# 📡 API Endpoints

## 🔐 Authentication

### Register

```http
POST /auth/register
```

Creates a new user and returns a JWT token.

### Login

```http
POST /auth/login
```

Authenticates an existing user and returns a JWT token.

### Example Response

```json
{
  "token": "jwt_token_here"
}
```

---

# 🛒 Products

### Create Product

```http
POST /products
```

**Access:** FARMER only

Requires:

```http
Authorization: Bearer <token>
```

---

### Get All Products

```http
GET /products
```

Returns all available products.

Requires authentication.

---

### Get My Products

```http
GET /products/me
```

Returns products owned by the authenticated farmer.

Requires authentication.

---

### Update Product

```http
PUT /products/{id}
```

**Access:** FARMER only

The authenticated farmer must also be the owner of the product.

---

### Delete Product

```http
DELETE /products/{id}
```

**Access:** FARMER only

The authenticated farmer must also be the owner of the product.

---

# 🧩 Project Structure

The project follows a feature-independent layered structure:

```text
src/main/java/faas_platform
│
├── controllers
│   ├── AuthController
│   └── ProductController
│
├── services
│   ├── UserService
│   └── ProductService
│
├── repositories
│   ├── UserRepository
│   └── ProductRepository
│
├── models
│   ├── User
│   └── Product
│
├── dto
│   ├── RegisterRequest
│   ├── LoginRequest
│   ├── AuthResponse
│   ├── ProductRequest
│   └── ProductResponse
│
├── mappers
│   └── ProductMapper
│
└── security
    ├── SecurityConfig
    ├── JwtService
    └── JwtAuthenticationFilter
```

---

# 🧠 Important Design Decisions

## DTO Separation

JPA entities are not returned directly from controllers.

Instead:

```text
Entity
  ↓
Mapper
  ↓
Response DTO
```

This provides better control over the API response and avoids exposing internal entity relationships.

---

## BCrypt Password Hashing

Passwords are never stored as plain text.

The application uses:

```text
BCryptPasswordEncoder
```

for password hashing and verification.

---

## Stateless JWT Authentication

The backend does not maintain a traditional server-side login session.

Each protected request contains the JWT:

```http
Authorization: Bearer <token>
```

Spring Security authenticates the request through the JWT authentication filter.

---

## Product Ownership

Authorization is not limited to checking the user's role.

The system also checks whether the authenticated user owns the requested product before allowing update or deletion.

---

# 🧰 Technologies

* **Java**
* **Spring Boot**
* **Spring Security**
* **Spring Data JPA**
* **Hibernate**
* **PostgreSQL**
* **JWT**
* **BCrypt**
* **Maven**
* **Postman**
* **Git / GitHub**

---

# 🧪 API Testing

The APIs are tested using **Postman**.

Current testing covers:

* User registration
* User login
* JWT authentication
* Protected endpoints
* FARMER authorization
* BUYER authorization
* Product creation
* Product retrieval
* Product ownership
* Product update
* Product deletion

---

# 🚧 Upcoming Features

The following features are planned but are **not implemented yet**.

## 📦 Orders Module

Planned functionality:

* Create orders
* Order items
* Order status
* Order history
* Order tracking
* Product quantity management

## 👤 User Management

Planned functionality:

* User profile
* Update user information
* User management

## 🛡️ Global Exception Handling

Planned improvement:

* Centralized exception handling
* Structured API error responses
* Proper HTTP status codes
* Validation error responses

Example:

```json
{
  "status": 404,
  "message": "Product not found"
}
```

## ✅ Request Validation

Planned validation using Bean Validation:

```text
@NotBlank
@NotNull
@Positive
@Email
```

---

# 🎯 Project Goals

The goal of this project is to build a backend that reflects real-world development practices rather than only implementing basic CRUD operations.

Main goals:

* Clean architecture
* Secure authentication
* Role-based authorization
* Ownership-based authorization
* DTO-based API design
* Separation of concerns
* Maintainable code
* Scalable architecture
* Real-world Git workflow
* Frontend-ready REST APIs

---

# 📌 Current Status

### ✅ Completed

* Spring Boot project setup
* PostgreSQL database integration
* User entity
* User registration
* User login
* BCrypt password hashing
* JWT token generation
* JWT authentication filter
* Spring Security configuration
* Role-based authorization
* FARMER / BUYER roles
* Product entity
* Product creation
* Product retrieval
* Get current user's products
* ProductRequest DTO
* ProductResponse DTO
* ProductMapper
* Product ownership authorization
* Product update
* Product deletion
* Postman API testing

### 🚧 In Progress

* Global exception handling
* Request validation
* Improving API error responses

### 🔮 Planned

* Orders
* Order tracking
* User profile management
* Additional marketplace functionality
* Admin functionality

---

# 🧭 Development Approach

This project is being developed as a practical backend engineering project with focus on:

* Understanding **why** architectural decisions are made
* Applying Spring Boot in real-world scenarios
* Understanding Spring Security internally
* Designing secure REST APIs
* Separating business logic from HTTP concerns
* Working with relational databases
* Testing APIs with Postman
* Using Git/GitHub for version control
* Building features incrementally like a real backend project

---

## 👨‍💻 Author

**Mohammad Tamimi**

Backend Developer in progress 🚀

Focused on becoming a **Junior Backend Engineer — Java & Spring Boot**.
