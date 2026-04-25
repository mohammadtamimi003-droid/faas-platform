# 🌾 FaaS Platform (Farming-as-a-Service) Backend

A production-style backend system built using Java & Spring Boot that connects farmers with buyers through a scalable and secure marketplace architecture.

---

## 🚀 Project Overview

FaaS (Farming-as-a-Service) is a backend platform designed to simulate a real-world agricultural marketplace where:

- Farmers can register and publish their products
- Buyers can browse and purchase agricultural products
- Secure authentication is enforced using JWT-based security

This project is built with a clean architecture approach inspired by real-world backend systems used in startups.

---

## 🏗️ Architecture

The project follows a layered architecture:

- Controller Layer → Handles HTTP requests/responses only
- Service Layer → Contains business logic
- Repository Layer → Handles database operations
- DTO Layer → Data transfer between layers
- Model Layer → Entity definitions

This ensures separation of concerns and maintainability.

---

## 🔐 Authentication & Security

Authentication is implemented using JWT-based stateless security.

### Features:
- User Registration
- User Login
- Password Encryption using BCrypt
- JWT Token Generation
- Role-based access control (FARMER / BUYER)
- Spring Security configuration

### Security Flow:
1. User logs in and receives JWT token
2. Token is sent in request headers:  
   Authorization: Bearer <token>
3. JWT Filter validates the token
4. User is authenticated and stored in Security Context
5. Request is forwarded to secured endpoints

---

## 🧠 Key Technologies

- Java
- Spring Boot
- Spring Security
- PostgreSQL
- Hibernate (JPA)
- JWT (JSON Web Tokens)
- BCrypt Password Encoder

---

## 📦 Current Features

### 🔐 Authentication Module
- Register API (/auth/register)
- Login API (/auth/login)
- JWT Token generation
- Role-based user system

### 🧑‍💻 User Roles
- FARMER → Can add products (future feature)
- BUYER → Can browse products (future feature)

---

## 📡 API Endpoints

### Auth Controller

#### Register
POST /auth/register

#### Login
POST /auth/login

### Response Example:
{
"token": "jwt_token_here"
}

---

## 🚧 Upcoming Features

### 🛒 Marketplace Module
- Product Entity
- Create Product (Farmer only)
- Get All Products
- Get Product By ID

### 📦 Orders System
- Place Orders
- Order Tracking
- Order History

### 🧑‍💼 Admin Dashboard (Future)
- Manage users
- Manage products

---

## 🎯 Project Goals

This project aims to simulate a real production backend system with:

- Scalable architecture
- Secure authentication system
- Clean code principles
- Ready for frontend integration (Flutter / Web)

---

## 📌 Current Status

- Authentication System Completed
- JWT Token Generation Working
- Spring Security Configured
- JWT Filter (Next Step)
- Product Module (Upcoming)

---

## 🧭 Developer Notes

This project is built as part of backend development learning with focus on:

- System design thinking
- Security-first approach
- Production-level code structure
- Real-world backend workflows

---

## 👨‍💻 Author

Backend Developer in progress 🚀  
Focused on becoming Junior Backend Engineer (Spring Boot)