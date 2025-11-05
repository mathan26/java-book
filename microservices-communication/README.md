# Microservices Communication - E-Commerce System

A comprehensive microservices architecture demonstrating distributed transactions, Saga pattern, inter-service communication, and resilience patterns.

## 🏗️ Architecture

This project demonstrates a real-world e-commerce microservices system with:

1. **Order Service** (Port: 8081) - Order management and orchestration
2. **Payment Service** (Port: 8082) - Payment processing
3. **Inventory Service** (Port: 8083) - Stock management
4. **Notification Service** (Port: 8084) - Event-driven notifications

## 🎯 Interview Topics Covered

### 1. Microservice Communication
- **Synchronous Communication**: REST API with Feign Client
- **Asynchronous Communication**: RabbitMQ message queues
- **Service Discovery**: Direct service-to-service calls

### 2. Distributed Transactions
- **Saga Pattern (Orchestration)**: Centralized orchestration of distributed transactions
- **Compensation Logic**: Rollback mechanisms for failed transactions
- **Transaction Management**: Per-service transaction control

### 3. Resilience Patterns
- **Circuit Breaker**: Resilience4j implementation
- **Retry Mechanism**: Automatic retry for failed calls
- **Fallback Methods**: Graceful degradation

### 4. Event-Driven Architecture
- **RabbitMQ**: Message queue for async communication
- **Event Publishing**: Order events publication
- **Event Consumption**: Notification service listening to events

### 5. Testing
- **Unit Tests**: Service layer testing with Mockito
- **Integration Tests**: End-to-end testing
- **Test Coverage**: Comprehensive test scenarios

## 🚀 Features

### Order Service
- Create orders with multiple items
- Saga orchestration for distributed transactions
- Circuit breaker for external service calls
- Event publishing for order lifecycle

### Payment Service
- Process payments
- Refund functionality
- Transaction management
- Payment gateway simulation

### Inventory Service
- Reserve inventory
- Release inventory (compensation)
- Confirm inventory
- Stock management

### Notification Service
- Event-driven notifications
- Multiple notification types
- Async message processing

## 📋 Prerequisites

- Java 17+
- Maven 3.6+
- RabbitMQ (for async communication)
- IDE (IntelliJ IDEA, Eclipse, or VS Code)

## 🛠️ Setup & Installation

### 1. Install RabbitMQ

**Windows:**
```bash
# Download and install from https://www.rabbitmq.com/download.html
# Or use Docker:
docker run -d --name rabbitmq -p 5672:5672 -p 15672:15672 rabbitmq:management
```

**Mac:**
```bash
brew install rabbitmq
brew services start rabbitmq
```

**Linux:**
```bash
sudo apt-get install rabbitmq-server
sudo systemctl start rabbitmq-server
```

### 2. Build All Services

```bash
cd microservices-communication
mvn clean install
```

### 3. Run Services

Run each service in separate terminals:

**Terminal 1 - Order Service:**
```bash
cd order-service
mvn spring-boot:run
```

**Terminal 2 - Payment Service:**
```bash
cd payment-service
mvn spring-boot:run
```

**Terminal 3 - Inventory Service:**
```bash
cd inventory-service
mvn spring-boot:run
```

**Terminal 4 - Notification Service:**
```bash
cd notification-service
mvn spring-boot:run
```

## 📚 API Documentation

### Order Service APIs

#### Create Order
```http
POST http://localhost:8081/api/orders
Content-Type: application/json

{
  "userId": 1,
  "items": [
    {
      "productId": 1,
      "productName": "Laptop",
      "quantity": 1,
      "price": 1000.00
    },
    {
      "productId": 2,
      "productName": "Smartphone",
      "quantity": 2,
      "price": 500.00
    }
  ]
}
```

#### Get Order by ID
```http
GET http://localhost:8081/api/orders/{id}
```

#### Get Orders by User ID
```http
GET http://localhost:8081/api/orders/user/{userId}
```

#### Cancel Order
```http
DELETE http://localhost:8081/api/orders/{id}
```

### Payment Service APIs

#### Process Payment
```http
POST http://localhost:8082/api/payments/process
Content-Type: application/json

{
  "orderId": 1,
  "userId": 1,
  "amount": 2000.00,
  "paymentMethod": "CREDIT_CARD"
}
```

#### Refund Payment
```http
POST http://localhost:8082/api/payments/refund/{orderId}
```

### Inventory Service APIs

#### Reserve Inventory
```http
POST http://localhost:8083/api/inventory/reserve
Content-Type: application/json

{
  "orderId": 1,
  "items": [
    {
      "productId": 1,
      "quantity": 1
    },
    {
      "productId": 2,
      "quantity": 2
    }
  ]
}
```

#### Release Inventory
```http
PUT http://localhost:8083/api/inventory/release
Content-Type: application/json

{
  "orderId": 1,
  "items": [
    {
      "productId": 1,
      "quantity": 1
    }
  ]
}
```

## 🔄 Saga Pattern Flow

### Order Processing Flow

1. **Create Order** → Order Service creates order with PENDING status
2. **Reserve Inventory** → Saga orchestrator calls Inventory Service
   - If fails → Order marked as FAILED
3. **Process Payment** → Saga orchestrator calls Payment Service
   - If fails → Compensation: Release inventory, Order marked as FAILED
4. **Confirm Order** → Order status updated to CONFIRMED
5. **Publish Events** → Order events published to RabbitMQ

### Compensation Logic

- **Payment Failure**: Release reserved inventory
- **Inventory Failure**: Order marked as FAILED immediately
- **Any Failure**: Order status updated to FAILED

## 🧪 Testing

### Run All Tests

```bash
mvn test
```

### Run Tests for Specific Service

```bash
cd order-service
mvn test
```

### Test Scenarios

1. **Successful Order Processing**
   - Order created
   - Inventory reserved
   - Payment processed
   - Order confirmed

2. **Payment Failure Scenario**
   - Order created
   - Inventory reserved
   - Payment fails
   - Inventory released (compensation)
   - Order marked as FAILED

3. **Inventory Failure Scenario**
   - Order created
   - Inventory reservation fails
   - Order marked as FAILED immediately

4. **Circuit Breaker Testing**
   - Simulate service downtime
   - Verify circuit breaker opens
   - Verify fallback methods

## 📊 Circuit Breaker Configuration

Configured in `order-service/application.yml`:

```yaml
resilience4j:
  circuitbreaker:
    instances:
      paymentService:
        failureRateThreshold: 50
        waitDurationInOpenState: 10s
        slidingWindowSize: 10
  retry:
    instances:
      paymentService:
        maxAttempts: 3
        waitDuration: 1000
```

## 🎓 Interview Questions Covered

### Microservice Communication
- How do microservices communicate?
- What are the differences between synchronous and asynchronous communication?
- How to implement service-to-service communication?

### Distributed Transactions
- How to handle distributed transactions?
- What is the Saga pattern?
- What is the difference between Saga Orchestration and Choreography?
- How to implement compensation logic?

### Resilience Patterns
- What is a Circuit Breaker?
- How to implement retry mechanisms?
- What are fallback strategies?

### Event-Driven Architecture
- What is event-driven architecture?
- How to implement event-driven communication?
- What are the benefits of async messaging?

### Testing
- How to test microservices?
- How to test distributed systems?
- How to mock external services?

## 🔧 Configuration

### Service Ports
- Order Service: 8081
- Payment Service: 8082
- Inventory Service: 8083
- Notification Service: 8084

### Database
- All services use H2 in-memory database
- Access H2 console: `http://localhost:8081/h2-console` (for each service)

### RabbitMQ
- Host: localhost
- Port: 5672
- Management UI: http://localhost:15672 (if using Docker with management plugin)

## 📝 Notes

- This is a demonstration project for learning purposes
- For production, consider:
  - Using PostgreSQL instead of H2
  - Implementing service discovery (Eureka/Consul)
  - Adding API Gateway
  - Implementing distributed tracing
  - Adding monitoring and logging
  - Using Docker and Kubernetes
  - Implementing proper security

## 🤝 Contributing

Feel free to fork this project and add more features!

## 📄 License

This project is for educational purposes.

