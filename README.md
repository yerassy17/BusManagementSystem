#  Bus Management System ENDTERM

This project is the final milestone of the course project, developed as a **Backend Web Application** for managing public transport data.  
The system is based on the subject area **Bus / Transport Management System**.

The application evolved from a simple console-based program into a structured backend solution with **REST API**, **PostgreSQL**, and **clean layered architecture**.

---

##  UPDATES (Endterm Features)

- **REST API (CRUD):** Full Create, Read, Update, Delete operations for buses.
- **Database Integration:** Persistent storage using PostgreSQL and JDBC.
- **Console & API Interaction:** Data can be modified and viewed through console menu and HTTP requests.
- **Filtering Logic:** Filtering buses by capacity using Java Streams and lambda expressions.
- **SOLID Architecture:** Clear separation into Controller, Service, DAO, Domain, and Utility layers.
- **Unit Testing:** Basic unit tests implemented to validate business logic.

---

##  Architecture & Design (SOLID)

The project follows core **SOLID principles**:

### **Single Responsibility Principle (SRP)**
- `BusController` handles HTTP requests.
- `BusService` contains business logic.
- `BusDAO` is responsible for database access only.

### **Open/Closed Principle (OCP)**
- Business logic can be extended without modifying existing repository implementations.

### **Liskov Substitution Principle (LSP)**
- `Bus` extends the abstract class `Transport` without breaking behavior.

### **Interface Segregation Principle (ISP)**
- Repository interfaces expose only required methods.

### **Dependency Inversion Principle (DIP)**
- Service layer depends on abstractions (interfaces), not concrete DAO implementations.

---

##  Tech Stack

- **Language:** Java 17+
- **Framework:** Spring Boot
- **Database:** PostgreSQL
- **Data Access:** JDBC
- **API:** REST (JSON)
- **Testing:** JUnit
- **Build Tool:** Maven
- **IDE:** IntelliJ IDEA

---

##  REST API Documentation

Base URL:
http://localhost:8080/


### **Bus API**

| Method | Endpoint        | Description          |
|------|-----------------|----------------------|
| GET  | /buses          | Get all buses        |
| POST | /buses          | Add a new bus        |
| PUT  | /buses/{id}     | Update bus data      |
| DELETE | /buses/{id}   | Delete bus by ID     |

---

## Project Structure

```text
src/
├── controller/
│   └── BusController.java
├── service/
│   └── BusService.java
├── dao/
│   ├── BusDAO.java
│   └── DBConnection.java
├── domain/
│   ├── Bus.java
│   └── Transport.java
├── util/
│   └── Assignment8Demo.java
└── TransportApplication.java
```
### Database Setup
```sql 
CREATE DATABASE transport_db;

CREATE TABLE bus (

id SERIAL PRIMARY KEY,
number VARCHAR(20),

capacity INT,

route VARCHAR(50) 

);
```

### Configuration
Update database credentials in DBConnection.java:
```java
private static final String URL = "jdbc:postgresql://localhost:5432/transport_db";

private static final String USER = "postgres";

private static final String PASSWORD = "your_password";
```
### How to run
1)Open the project in IntelliJ IDEA

2)Configure PostgreSQL database

3)Run TransportApplication.java

4)Test endpoints using Postman or IntelliJ HTTP Client

### Testing
Unit tests are included to verify:

- filtering logic

- correctness of service methods

Student: Yerassyl Balktybay

Group: SE-2504
