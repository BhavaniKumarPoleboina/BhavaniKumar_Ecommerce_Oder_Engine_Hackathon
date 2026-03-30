# BhavaniKumar_Ecommerce_Oder_Engine_Hackathon
# 🛒 Distributed E-Commerce Order Engine

## 📌 Project Overview

This project is a **distributed e-commerce backend system simulation** built using **Spring Boot (Backend)** and **Angular (Frontend)**.

It mimics real-world systems used by large platforms like Amazon/Flipkart by handling:

* Multiple users accessing products
* Inventory management with stock reservation
* Order lifecycle management
* Payment failures and rollback
* Concurrency and system failures

The goal is to demonstrate **scalable backend architecture**, **data consistency**, and **real-time system behavior**.

---

## 🚀 Features Implemented

### ✅ Product Management

* Add products
* Prevent duplicate product IDs
* Update stock
* View all products

### ✅ Cart System

* Separate cart for each user
* Add, remove, update items
* Stock validation before adding

### ✅ Inventory Management

* Real-time stock reservation
* Stock release on cart removal
* Prevent overselling
* Low stock alerts

### ✅ Concurrency Handling

* Simulated multiple users accessing same product
* Logical locking using synchronized methods

### ✅ Order Management

* Convert cart → order
* Atomic operations (all or nothing)
* Order filtering & search
* Cancel orders

### ✅ Payment Simulation

* Random success/failure
* Automatic rollback on failure

### ✅ Transaction Rollback

* Restore stock on failure
* Maintain system consistency

### ✅ Order State Machine

* CREATED → PENDING → PAID → SHIPPED → DELIVERED
* FAILED / CANCELLED states handled
* Invalid transitions prevented

### ✅ Discount & Coupon Engine

* 10% discount for orders > ₹1000
* 5% extra for quantity > 3
* Coupons:

  * SAVE10 → 10% off
  * FLAT200 → ₹200 off

### ✅ Inventory Alerts

* Low stock detection
* Prevent purchase if stock = 0

### ✅ Return & Refund System

* Partial returns supported
* Stock updated accordingly

### ✅ Event-Driven System

* Event queue simulation
* Ordered execution of events

### ✅ Audit Logging

* Immutable logs with timestamps

### ✅ Fraud Detection

* Detects rapid multiple orders
* Flags suspicious high activity

### ✅ Failure Injection

* Simulated failures:

  * Payment
  * Order creation
  * Inventory updates

### ✅ Idempotency

* Prevent duplicate orders on repeated clicks

### ✅ Microservice Simulation

Modules:

* Product Service
* Cart Service
* Order Service
* Payment Service
* Inventory Service

---

## 🧠 Design Approach

### 🔹 Architecture

* Layered architecture (Controller → Service → Repository)
* Microservice-inspired modular structure

### 🔹 Key Concepts Used

* **Synchronization** → prevent race conditions
* **Transaction-like behavior** → rollback on failure
* **Event Queue** → simulate async processing
* **DTO & Service Layer** → clean separation
* **REST APIs** → communication between frontend & backend

### 🔹 Data Consistency

* Stock reservation before order
* Rollback on payment failure
* Atomic order placement

---

## ⚠️ Assumptions

* Single database (can be scaled later)
* In-memory event queue
* Random payment simulation (no real gateway)
* Basic authentication (no JWT implemented)
* Single-node deployment (no distributed cluster)

---

## 🛠️ Tech Stack

### Backend

* Java
* Spring Boot
* Spring Data JPA
* Hibernate
* MySQL 

### Frontend

* Angular
* TypeScript
* HTML / CSS

---

## ▶️ How to Run the Project

### 🔹 Backend (Spring Boot)

1. Open project in IDE (IntelliJ / Eclipse)
2. Configure database in `application.properties`
3. Run the application:

```bash
mvn spring-boot:run
```

Backend runs on:

```
http://localhost:8080
```

---

### 🔹 Frontend (Angular)

1. Extract Angular ZIP
2. Open terminal in project folder
3. Install dependencies:

```bash
npm install
```

4. Run Angular app:

```bash
ng serve
```

Frontend runs on:

```
http://localhost:4200
```

---

## 🧪 Sample APIs

### Product APIs

* `POST /products`
* `GET /products`

### Cart APIs

* `POST /cart/add`
* `GET /cart/{userId}`

### Order APIs

* `POST /orders/place/{userId}`
* `GET /orders`

### Inventory APIs

* `GET /inventory/low-stock`

---

## 🎯 Key Highlights

* Handles **real-world backend challenges**
* Implements **concurrency & locking**
* Demonstrates **transaction rollback**
* Simulates **distributed system behavior**
* Clean and modular **microservice-like design**

---

## 📌 Future Enhancements

* JWT Authentication
* Kafka for real event-driven system
* Redis caching
* Docker deployment
* Cloud hosting (AWS)
* Real-time updates using WebSocket

---

## 👨‍💻 Author

Bhavani Kumar
B.Tech (Information Technology)
Full-Stack Developer (Java + Angular)

---

## ⭐ Conclusion

This project demonstrates how modern e-commerce platforms handle:

* High concurrency
* Data consistency
* Fault tolerance
* Scalability

It is a **strong real-world project** suitable for interviews and hackathons.

