# SOLID Principles - Java Demo (Maven)

This minimal project demonstrates each SOLID principle in a cohesive, runnable example.

## Run

```bash
mvn -q -e -DskipTests exec:java
```

On Windows PowerShell, from the project root:

```powershell
mvn -q -DskipTests exec:java
```

## Structure & Principles

- SRP (Single Responsibility)
  - `reporting/InvoiceTotalsCalculator`: calculates totals
  - `reporting/InvoicePrinter`: prints totals
  - Keeps calculation and presentation separate.

- OCP (Open/Closed)
  - `pricing/PricingStrategy` with implementations `NoDiscount`, `PercentageDiscount`
  - Extend with new strategies without modifying existing code.

- LSP (Liskov Substitution)
  - `geometry/Shape` with `Rectangle`, `Circle` implementing `area()`
  - `Application` computes a total area via the common contract.

- ISP (Interface Segregation)
  - `repository/Readable` and `repository/Writable` small interfaces
  - Classes can be read-only without being forced to implement write.

- DIP (Dependency Inversion)
  - `checkout/CheckoutService` depends on abstractions `Notifier` and `PricingStrategy`
  - `notification/EmailNotifier` is injected at composition time.

## Entrypoint

- `com.example.solid.Application` wires everything and prints sample outputs.

## Java Version

- Configured for Java 17 via Maven Compiler Plugin.
# User Microservice - Spring Boot Interview Topics Demo

A comprehensive Spring Boot microservice that demonstrates all key interview topics and best practices.

## 🚀 Features Covered

### Core Spring Boot Concepts
- ✅ **Dependency Injection** - Using `@Autowired`, `@RequiredArgsConstructor`
- ✅ **Spring Boot Auto-Configuration**
- ✅ **Application Properties/YAML Configuration**
- ✅ **Spring Boot Actuator** - Health checks and monitoring endpoints

### Database & Persistence
- ✅ **JPA/Hibernate** - Entity relationships, `@Entity`, `@Table`
- ✅ **Repository Pattern** - `JpaRepository` with custom queries
- ✅ **Transaction Management** - `@Transactional` annotation
- ✅ **Database Migrations** - H2 in-memory database

### REST API Development
- ✅ **RESTful API Design** - Proper HTTP methods and status codes
- ✅ **Request/Response DTOs** - Data Transfer Objects pattern
- ✅ **API Documentation** - Swagger/OpenAPI 3.0
- ✅ **Response Entity** - Standardized API responses

### Validation & Error Handling
- ✅ **Bean Validation** - `@Valid`, `@NotNull`, `@Email`, `@Size`
- ✅ **Global Exception Handler** - `@RestControllerAdvice`
- ✅ **Custom Exceptions** - `ResourceNotFoundException`, `DuplicateResourceException`
- ✅ **Validation Error Messages** - Structured error responses

### Security
- ✅ **Spring Security** - Authentication and authorization
- ✅ **JWT Token Authentication** - Stateless authentication
- ✅ **Password Encryption** - BCrypt password encoder
- ✅ **Role-Based Access Control (RBAC)** - User roles (USER, ADMIN, MODERATOR)
- ✅ **Security Filter Chain** - Custom JWT authentication filter

### Design Patterns
- ✅ **Service Layer Pattern** - Business logic separation
- ✅ **Repository Pattern** - Data access abstraction
- ✅ **DTO Pattern** - Data Transfer Objects
- ✅ **Mapper Pattern** - MapStruct for entity-DTO conversion
- ✅ **Builder Pattern** - Lombok `@Builder`

### Additional Features
- ✅ **Caching** - Spring Cache with Caffeine
- ✅ **Logging** - SLF4J with Lombok `@Slf4j`
- ✅ **Method Security** - `@EnableMethodSecurity`
- ✅ **Command Line Runner** - Data initialization

### Testing
- ✅ **Unit Tests** - Service layer testing with Mockito
- ✅ **Integration Tests** - Controller testing with MockMvc
- ✅ **Test Security** - `@WithMockUser` for security testing

## 📋 Prerequisites

- Java 17 or higher
- Maven 3.6+
- IDE (IntelliJ IDEA, Eclipse, or VS Code)

## 🛠️ Setup & Installation

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd microservice
   ```

2. **Build the project**
   ```bash
   mvn clean install
   ```

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

   Or run the main class: `UserMicroserviceApplication`

## 📚 API Endpoints

### Authentication Endpoints

#### Login
```http
POST /api/auth/login
Content-Type: application/json

{
  "username": "admin",
  "password": "admin123"
}
```

Response:
```json
{
  "success": true,
  "message": "Login successful",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "type": "Bearer",
    "user": {
      "id": 1,
      "username": "admin",
      "email": "admin@example.com",
      "firstName": "Admin",
      "lastName": "User",
      "role": "ADMIN"
    }
  }
}
```

### User Management Endpoints

#### Create User
```http
POST /api/users
Authorization: Bearer <token>
Content-Type: application/json

{
  "username": "newuser",
  "email": "newuser@example.com",
  "password": "password123",
  "firstName": "New",
  "lastName": "User"
}
```

#### Get All Users
```http
GET /api/users
Authorization: Bearer <token>
```

#### Get User by ID
```http
GET /api/users/{id}
Authorization: Bearer <token>
```

#### Update User
```http
PUT /api/users/{id}
Authorization: Bearer <token>
Content-Type: application/json

{
  "username": "updateduser",
  "email": "updated@example.com",
  "firstName": "Updated",
  "lastName": "User"
}
```

#### Delete User
```http
DELETE /api/users/{id}
Authorization: Bearer <token>
```

## 🔍 API Documentation

Swagger UI is available at: `http://localhost:8080/swagger-ui.html`

OpenAPI JSON: `http://localhost:8080/v3/api-docs`

## 🧪 Testing

### Run all tests
```bash
mvn test
```

### Run specific test class
```bash
mvn test -Dtest=UserServiceTest
```

## 📊 Actuator Endpoints

- Health: `http://localhost:8080/actuator/health`
- Info: `http://localhost:8080/actuator/info`
- Metrics: `http://localhost:8080/actuator/metrics`
- Prometheus: `http://localhost:8080/actuator/prometheus`

## 🔐 Default Users

The application initializes with two default users:

1. **Admin User**
   - Username: `admin`
   - Password: `admin123`
   - Role: ADMIN

2. **Regular User**
   - Username: `user`
   - Password: `user123`
   - Role: USER

## 🏗️ Project Structure

```
src/
├── main/
│   ├── java/com/example/usermicroservice/
│   │   ├── config/          # Configuration classes
│   │   ├── controller/       # REST controllers
│   │   ├── dto/             # Data Transfer Objects
│   │   ├── entity/          # JPA entities
│   │   ├── exception/       # Custom exceptions and handlers
│   │   ├── mapper/          # MapStruct mappers
│   │   ├── repository/      # JPA repositories
│   │   ├── security/        # Security configuration
│   │   └── service/         # Business logic services
│   └── resources/
│       └── application.yml  # Application configuration
└── test/
    └── java/                # Test classes
```

## 💡 Interview Topics Covered

### Architecture & Design
- Layered Architecture (Controller → Service → Repository)
- SOLID Principles
- Design Patterns (Repository, DTO, Mapper, Builder)
- Separation of Concerns

### Spring Framework
- Dependency Injection
- Aspect-Oriented Programming (AOP)
- Transaction Management
- Spring Security
- Spring Data JPA

### Best Practices
- RESTful API Design
- Exception Handling
- Validation
- Logging
- Caching
- Security Best Practices

### Testing
- Unit Testing
- Integration Testing
- Mocking with Mockito
- Test Security

## 🔧 Configuration

Key configuration in `application.yml`:
- Database: H2 in-memory database
- JWT Secret: Configurable via environment variable
- Cache: Caffeine cache with TTL
- Logging: Debug level for development

## 📝 Notes

- This is a demonstration project covering interview topics
- For production, consider:
  - Using PostgreSQL instead of H2
  - Adding database migrations (Flyway/Liquibase)
  - Implementing refresh tokens
  - Adding rate limiting
  - Enhanced logging and monitoring
  - Docker containerization
  - CI/CD pipeline

## 🤝 Contributing

Feel free to fork this project and add more features!

## 📄 License

This project is for educational purposes.


