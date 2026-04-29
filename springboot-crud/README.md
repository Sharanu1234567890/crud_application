# Spring Boot CRUD REST API

A clean, interview-ready Spring Boot project with full CRUD operations, proper layering, global exception handling, and validation.

---

## 🏗️ Project Structure

```
src/main/java/com/example/crudapi/
│
├── CrudApiApplication.java          ← Entry point
│
├── controller/
│   └── ProductController.java       ← REST endpoints
│
├── service/
│   └── ProductService.java          ← Service interface
│
├── serviceImpl/
│   └── ProductServiceImpl.java      ← Business logic
│
├── repository/
│   └── ProductRepository.java       ← DB queries (JPA)
│
├── entity/
│   └── Product.java                 ← JPA Entity / DB table
│
├── dto/
│   ├── ProductRequestDTO.java       ← Incoming request + validation
│   └── ProductResponseDTO.java      ← Outgoing clean response
│
├── response/
│   └── ApiResponse.java             ← Standard response wrapper
│
└── exception/
    ├── ResourceNotFoundException.java
    └── GlobalExceptionHandler.java  ← Centralized error handling
```

---

## ⚙️ Setup

### 1. MySQL Setup
```sql
CREATE DATABASE cruddb;
```

### 2. Update `application.properties`
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/cruddb
spring.datasource.username=root
spring.datasource.password=your_password   ← change this
```

### 3. Run the Application
```bash
mvn spring-boot:run
```

---

## 📡 API Endpoints

| Method | URL | Description |
|--------|-----|-------------|
| POST | `/api/v1/products` | Create product |
| GET | `/api/v1/products` | Get all products |
| GET | `/api/v1/products/{id}` | Get product by ID |
| PUT | `/api/v1/products/{id}` | Update product |
| DELETE | `/api/v1/products/{id}` | Delete product |
| GET | `/api/v1/products/category/{category}` | Filter by category |
| GET | `/api/v1/products/search?name=laptop` | Search by name |
| GET | `/api/v1/products/price-range?minPrice=100&maxPrice=500` | Filter by price |
| GET | `/api/v1/products/low-stock?threshold=10` | Low stock alert |

---

## 📋 Sample Request / Response

### Create Product (POST `/api/v1/products`)

**Request Body:**
```json
{
  "name": "Gaming Laptop",
  "description": "High performance laptop",
  "price": 999.99,
  "quantity": 50,
  "category": "Electronics",
  "active": true
}
```

**Response:**
```json
{
  "success": true,
  "message": "Product created successfully",
  "data": {
    "id": 1,
    "name": "Gaming Laptop",
    "description": "High performance laptop",
    "price": 999.99,
    "quantity": 50,
    "category": "Electronics",
    "active": true,
    "createdAt": "2024-01-15T10:30:00",
    "updatedAt": "2024-01-15T10:30:00"
  },
  "timestamp": "2024-01-15T10:30:00"
}
```

### Validation Error Response (400)
```json
{
  "success": false,
  "message": "Validation failed",
  "data": {
    "name": "Product name is required",
    "price": "Price must be greater than 0"
  }
}
```

### Not Found Error Response (404)
```json
{
  "success": false,
  "message": "Product not found with id : '99'",
  "timestamp": "2024-01-15T10:30:00"
}
```

---

## 🎯 Key Interview Topics Covered

| Topic | Where |
|-------|-------|
| REST API design | `ProductController.java` |
| Service-Repository pattern | `service/` + `repository/` |
| DTO pattern | `dto/` folder |
| Bean Validation (`@Valid`) | `ProductRequestDTO.java` |
| Global Exception Handling | `GlobalExceptionHandler.java` |
| `@Transactional` usage | `ProductServiceImpl.java` |
| Custom JPQL + Native queries | `ProductRepository.java` |
| Lombok (`@Builder`, `@Slf4j`) | All classes |
| Constructor injection | `@RequiredArgsConstructor` |
| Generic API response wrapper | `ApiResponse.java` |
| Unit testing with Mockito | `ProductServiceTest.java` |

---

## 🔧 Common Things to Change

| What to change | Where |
|----------------|-------|
| Entity name/fields | `entity/Product.java` |
| DB credentials | `application.properties` |
| API base path | `@RequestMapping` in Controller |
| Add new endpoints | `ProductController.java` + `ProductService` |
| Add more queries | `ProductRepository.java` |

---

## 🧪 Run Tests
```bash
mvn test
```

---

## 🛠️ Tech Stack
- Java 17
- Spring Boot 3.2.0
- Spring Data JPA + Hibernate
- MySQL 8
- Lombok
- Bean Validation
- JUnit 5 + Mockito
