# 🚀 Order Management System

A secure full-stack **Order Management System** built using **Spring Boot**, **React**, **PostgreSQL**, and **JWT Authentication**.

The application demonstrates enterprise-level authentication, role-based authorization, RESTful APIs, and full-stack integration between React and Spring Boot.

---

# ✨ Features

### Authentication
- JWT Authentication
- Secure Login & Registration
- Password Encryption (BCrypt)
- Role-Based Authorization
- Protected REST APIs

### User
- Register a new account
- Login securely
- View personal profile
- Create orders
- View personal orders

### Admin
- View all users
- Delete users
- View all orders
- Delete orders
- Monitor application statistics

---

# 🛠 Tech Stack

### Backend
- Java 17
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- JWT
- Maven

### Frontend
- React
- Vite
- Mantine UI
- Axios
- React Router

### Database
- PostgreSQL

---

# 📂 Project Structure

```
Order-Management-System
│
├── order-api/
│   ├── controllers
│   ├── services
│   ├── repositories
│   ├── entities
│   ├── security
│   └── resources
│
├── order-ui/
│   ├── components
│   ├── pages
│   ├── context
│   ├── services
│   └── assets
│
└── README.md
```

---

# 🏗 Architecture

```
React Frontend
       │
       ▼
Spring Boot REST API
       │
       ▼
Spring Security + JWT
       │
       ▼
PostgreSQL Database
```

---

# 🔥 REST APIs

## Public APIs

- POST `/auth/signup`
- POST `/auth/authenticate`
- GET `/public/numberOfUsers`
- GET `/public/numberOfOrders`

### User APIs

- GET `/api/users/me`
- POST `/api/orders`

### Admin APIs

- GET `/api/users`
- GET `/api/users/{username}`
- DELETE `/api/users/{username}`
- GET `/api/orders`
- DELETE `/api/orders/{id}`

---

# ⚙️ Installation

## Clone Repository

```bash
git clone https://github.com/ELUCHURI-BAVAGHNA/order-management-system.git
```

---

## Backend

```bash
cd order-api
./mvnw spring-boot:run
```

---

## Frontend

```bash
cd order-ui
npm install
npm start
```

---

## PostgreSQL

Create a database named

```
orderdb
```

Update

```
order-api/src/main/resources/application.yml
```

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/orderdb
    username: postgres
    password: YOUR_PASSWORD
```

---

# 🔑 Default Login Credentials

### Administrator

```
Username : admin
Password : admin
```

### User

```
Username : user
Password : user
```

---

# 🚀 Future Improvements

- Order Status Tracking
- Search & Filtering
- Pagination
- Dashboard Analytics
- Export Orders
- Email Notifications
- Cloud Deployment

---

# 👨‍💻 Author

**Eluchuri Bavaghna**

GitHub

https://github.com/ELUCHURI-BAVAGHNA

---

# ⭐ If you like this project

Give the repository a ⭐ on GitHub.
