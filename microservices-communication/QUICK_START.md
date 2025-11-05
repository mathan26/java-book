# Quick Start Guide

## Prerequisites

1. **Java 17+** - Install JDK 17 or higher
2. **Maven 3.6+** - Install Maven build tool
3. **RabbitMQ** - Install RabbitMQ for message queue

## Installation Steps

### 1. Install RabbitMQ

**Option A: Using Docker (Recommended)**
```bash
docker run -d --name rabbitmq -p 5672:5672 -p 15672:15672 rabbitmq:management
```

**Option B: Install Locally**
- Windows: Download from https://www.rabbitmq.com/download.html
- Mac: `brew install rabbitmq && brew services start rabbitmq`
- Linux: `sudo apt-get install rabbitmq-server && sudo systemctl start rabbitmq-server`

### 2. Build All Services

```bash
cd microservices-communication
mvn clean install
```

### 3. Run Services

#### Option A: Run with Maven (Recommended for Development)

Open 4 separate terminals:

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

#### Option B: Run with Docker Compose

```bash
docker-compose up --build
```

This will start all services including RabbitMQ.

### 4. Verify Services

- Order Service: http://localhost:8081/actuator/health
- Payment Service: http://localhost:8082/actuator/health
- Inventory Service: http://localhost:8083/actuator/health
- Notification Service: http://localhost:8084/actuator/health
- RabbitMQ Management: http://localhost:15672 (guest/guest)

## Test the System

### 1. Create an Order

```bash
curl -X POST http://localhost:8081/api/orders \
  -H "Content-Type: application/json" \
  -d '{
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
  }'
```

### 2. Check Order Status

```bash
curl http://localhost:8081/api/orders/1
```

### 3. View Notifications

Check the Notification Service logs to see async notifications.

## Troubleshooting

### RabbitMQ Connection Issues

If services fail to connect to RabbitMQ:
1. Verify RabbitMQ is running: `docker ps` or `rabbitmqctl status`
2. Check RabbitMQ port: Default is 5672
3. Verify credentials: Default is guest/guest

### Service Port Conflicts

If a port is already in use:
1. Change the port in `application.yml`
2. Update service URLs in Feign clients

### Database Issues

All services use H2 in-memory database:
- Access H2 console: http://localhost:8081/h2-console
- JDBC URL: `jdbc:h2:mem:orderdb` (or respective database name)
- Username: `sa`
- Password: (empty)

## Next Steps

1. Explore the API documentation (Swagger UI)
2. Run unit tests: `mvn test`
3. Review the Saga pattern implementation
4. Test circuit breaker by stopping a service
5. Monitor RabbitMQ queues

## Common Commands

```bash
# Build all services
mvn clean install

# Run tests
mvn test

# Run specific service
cd order-service && mvn spring-boot:run

# Docker commands
docker-compose up -d          # Start all services
docker-compose down           # Stop all services
docker-compose logs -f        # View logs
docker-compose restart        # Restart services
```

