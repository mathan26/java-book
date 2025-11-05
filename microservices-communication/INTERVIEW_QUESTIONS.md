# Microservices Communication - Interview Questions

## Table of Contents
1. [Microservice Communication](#microservice-communication)
2. [Distributed Transactions](#distributed-transactions)
3. [Saga Pattern](#saga-pattern)
4. [Resilience Patterns](#resilience-patterns)
5. [Event-Driven Architecture](#event-driven-architecture)
6. [Testing](#testing)
7. [Transaction Management](#transaction-management)

## Microservice Communication

### Q1: How do microservices communicate with each other?

**Answer:**
Microservices can communicate in two ways:

1. **Synchronous Communication (REST/Feign Client)**
   - Direct HTTP calls
   - Request-response pattern
   - Example: Order Service calls Payment Service via Feign Client
   ```java
   @FeignClient(name = "payment-service", url = "http://localhost:8082")
   public interface PaymentServiceClient {
       @PostMapping("/api/payments/process")
       PaymentResponse processPayment(@RequestBody PaymentRequest request);
   }
   ```

2. **Asynchronous Communication (Message Queue)**
   - Event-driven architecture
   - Publisher-subscriber pattern
   - Example: Order events published to RabbitMQ
   ```java
   rabbitTemplate.convertAndSend("order.events", event);
   ```

### Q2: What are the advantages and disadvantages of synchronous vs asynchronous communication?

**Answer:**

**Synchronous Communication:**
- ✅ Advantages:
  - Immediate response
  - Simple to implement
  - Easy to debug
- ❌ Disadvantages:
  - Tight coupling
  - Blocking calls
  - Single point of failure
  - Latency issues

**Asynchronous Communication:**
- ✅ Advantages:
  - Loose coupling
  - Non-blocking
  - Better scalability
  - Resilience
- ❌ Disadvantages:
  - Eventual consistency
  - Complex error handling
  - Message ordering challenges
  - Debugging complexity

### Q3: What is Feign Client and how does it work?

**Answer:**
Feign Client is a declarative HTTP client that simplifies service-to-service communication.

**How it works:**
1. Define interface with `@FeignClient` annotation
2. Spring Cloud generates implementation at runtime
3. Makes HTTP calls using RestTemplate/WebClient under the hood
4. Integrates with circuit breaker and retry mechanisms

**Example from our project:**
```java
@FeignClient(name = "payment-service", url = "http://localhost:8082")
public interface PaymentServiceClient {
    @PostMapping("/api/payments/process")
    @CircuitBreaker(name = "paymentService")
    PaymentResponse processPayment(@RequestBody PaymentRequest request);
}
```

## Distributed Transactions

### Q4: What are distributed transactions and why are they challenging?

**Answer:**
Distributed transactions span multiple services, each with its own database.

**Challenges:**
1. **ACID Properties**: Hard to maintain across services
2. **Two-Phase Commit (2PC)**: Not suitable for microservices (blocking, single point of failure)
3. **Network Failures**: Services may fail independently
4. **Partial Failures**: Some services succeed, others fail
5. **Consistency**: Eventual consistency vs strong consistency

### Q5: How do you handle distributed transactions in microservices?

**Answer:**
Use the **Saga Pattern** instead of traditional 2PC:

1. **Saga Orchestration** (Centralized)
   - Orchestrator coordinates all steps
   - Example: Order Service orchestrates Payment and Inventory services
   - Steps: Reserve Inventory → Process Payment → Confirm Order
   - Compensation: If payment fails, release inventory

2. **Saga Choreography** (Distributed)
   - Each service publishes events
   - Services react to events
   - More decoupled but harder to track

**Our Implementation:**
```java
public void processOrder(Order order) {
    // Step 1: Reserve Inventory
    InventoryResponse inventoryResponse = inventoryServiceClient.reserveInventory(request);
    
    // Step 2: Process Payment
    PaymentResponse paymentResponse = paymentServiceClient.processPayment(request);
    
    // Step 3: Confirm Order
    order.setStatus(OrderStatus.CONFIRMED);
}
```

## Saga Pattern

### Q6: Explain the Saga Pattern in detail.

**Answer:**
Saga pattern manages distributed transactions using local transactions and compensation.

**Types:**
1. **Orchestration** (Centralized)
   - Orchestrator coordinates all steps
   - Pros: Easy to understand, centralized control
   - Cons: Single point of failure, tighter coupling

2. **Choreography** (Distributed)
   - Services publish/consume events
   - Pros: Loosely coupled, no single point of failure
   - Cons: Hard to track, complex debugging

**Our Implementation (Orchestration):**
```java
public void processOrder(Order order) {
    try {
        // Step 1: Reserve Inventory
        reserveInventory(order);
        
        // Step 2: Process Payment
        processPayment(order);
        
        // Step 3: Confirm Order
        confirmOrder(order);
    } catch (Exception e) {
        // Compensation: Rollback previous steps
        compensateInventory(order);
        order.setStatus(OrderStatus.FAILED);
    }
}
```

### Q7: What is compensation logic in Saga pattern?

**Answer:**
Compensation logic reverses the effects of completed steps when a subsequent step fails.

**Example from our project:**
```java
private void compensateInventory(Order order) {
    // If payment fails, release reserved inventory
    inventoryServiceClient.releaseInventory(inventoryRequest);
}
```

**Compensation Rules:**
- Each step must have a compensating action
- Compensations are idempotent
- Compensations may fail (need retry logic)

## Resilience Patterns

### Q8: What is a Circuit Breaker and why is it important?

**Answer:**
Circuit Breaker prevents cascading failures by stopping calls to failing services.

**States:**
1. **Closed** (Normal): Requests pass through
2. **Open** (Failing): Requests fail immediately, no calls made
3. **Half-Open** (Testing): Limited requests to test if service recovered

**Configuration in our project:**
```yaml
resilience4j:
  circuitbreaker:
    instances:
      paymentService:
        failureRateThreshold: 50
        waitDurationInOpenState: 10s
        slidingWindowSize: 10
```

**Implementation:**
```java
@CircuitBreaker(name = "paymentService", fallbackMethod = "processPaymentFallback")
PaymentResponse processPayment(PaymentRequest request);
```

### Q9: What is Retry Pattern and when to use it?

**Answer:**
Retry pattern automatically retries failed operations with exponential backoff.

**When to use:**
- Transient failures (network issues, temporary unavailability)
- Idempotent operations
- Timeout scenarios

**Configuration:**
```yaml
resilience4j:
  retry:
    instances:
      paymentService:
        maxAttempts: 3
        waitDuration: 1000
```

**Implementation:**
```java
@Retry(name = "paymentService")
PaymentResponse processPayment(PaymentRequest request);
```

### Q10: What is Fallback Pattern?

**Answer:**
Fallback provides alternative behavior when a service call fails.

**Example:**
```java
@CircuitBreaker(name = "paymentService", fallbackMethod = "processPaymentFallback")
PaymentResponse processPayment(PaymentRequest request);

default PaymentResponse processPaymentFallback(PaymentRequest request, Exception e) {
    return PaymentResponse.builder()
            .success(false)
            .message("Payment service is unavailable")
            .build();
}
```

## Event-Driven Architecture

### Q11: What is Event-Driven Architecture?

**Answer:**
Event-Driven Architecture uses events to trigger and communicate between services.

**Components:**
1. **Event Publisher**: Publishes events
2. **Event Consumer**: Subscribes to events
3. **Message Broker**: RabbitMQ, Kafka, etc.

**Example from our project:**
```java
// Publisher
public void publishOrderEvent(String eventType, Long userId, Long orderId) {
    Map<String, Object> event = new HashMap<>();
    event.put("eventType", eventType);
    event.put("userId", userId);
    event.put("orderId", orderId);
    rabbitTemplate.convertAndSend("order.events", event);
}

// Consumer
@RabbitListener(queues = "order.events")
public void handleOrderEvent(Map<String, Object> event) {
    // Process event
}
```

### Q12: What are the benefits of Event-Driven Architecture?

**Answer:**
- **Loose Coupling**: Services don't know about each other
- **Scalability**: Easy to add new consumers
- **Resilience**: Message queue persists messages
- **Asynchronous Processing**: Non-blocking operations
- **Event Sourcing**: Can replay events

## Testing

### Q13: How do you test microservices?

**Answer:**

1. **Unit Tests**: Test individual components
   ```java
   @ExtendWith(MockitoExtension.class)
   class OrderServiceTest {
       @Mock
       private OrderRepository orderRepository;
       
       @InjectMocks
       private OrderService orderService;
   }
   ```

2. **Integration Tests**: Test service interactions
   ```java
   @SpringBootTest
   class OrderServiceIntegrationTest {
       // Test with real dependencies
   }
   ```

3. **Contract Tests**: Verify API contracts
4. **End-to-End Tests**: Test complete flows

### Q14: How do you mock external services in tests?

**Answer:**
Use Mockito to mock Feign clients:

```java
@Mock
private PaymentServiceClient paymentServiceClient;

when(paymentServiceClient.processPayment(any()))
    .thenReturn(PaymentResponse.builder().success(true).build());
```

## Transaction Management

### Q15: How do you manage transactions in microservices?

**Answer:**

**Per-Service Transactions:**
- Each service manages its own database transaction
- Use `@Transactional` for local transactions
- Cannot span multiple services

**Distributed Transactions:**
- Use Saga pattern
- Each step is a local transaction
- Compensate if later steps fail

**Example:**
```java
@Transactional  // Local transaction
public void processOrder(Order order) {
    orderRepository.save(order);  // Transaction 1
    
    // Call external service (separate transaction)
    paymentServiceClient.processPayment(request);  // Transaction 2
    
    // Update order (transaction 1 continues)
    order.setStatus(OrderStatus.CONFIRMED);
    orderRepository.save(order);
}
```

### Q16: What is Eventual Consistency?

**Answer:**
Eventual consistency means data will be consistent across services eventually, but not immediately.

**Example:**
- Order Service creates order
- Payment Service processes payment
- Inventory Service updates stock
- All services eventually have consistent state

**Trade-offs:**
- ✅ Better performance and availability
- ❌ Temporary inconsistency
- ✅ Scales better than strong consistency

## Real-World Scenarios

### Q17: How would you handle a payment failure after inventory is reserved?

**Answer:**
Use Saga compensation logic:

```java
try {
    // Step 1: Reserve Inventory (Success)
    reserveInventory(order);
    
    // Step 2: Process Payment (Fails)
    processPayment(order);  // Throws exception
    
} catch (PaymentException e) {
    // Compensation: Release inventory
    releaseInventory(order);
    order.setStatus(OrderStatus.FAILED);
}
```

### Q18: How do you ensure idempotency in distributed systems?

**Answer:**
- Use unique identifiers (orderId, transactionId)
- Check if operation already performed
- Make operations idempotent (same result on multiple calls)

**Example:**
```java
Payment existingPayment = paymentRepository.findByOrderId(orderId);
if (existingPayment != null) {
    return existingPayment;  // Already processed
}
// Process new payment
```

### Q19: How do you handle service downtime?

**Answer:**
1. **Circuit Breaker**: Stop calling failing service
2. **Retry**: Retry with exponential backoff
3. **Fallback**: Return default/cached response
4. **Queue Messages**: Queue requests for later processing

### Q20: What is the difference between Saga Orchestration and Choreography?

**Answer:**

| Aspect | Orchestration | Choreography |
|--------|--------------|--------------|
| Control | Centralized (Orchestrator) | Distributed (Events) |
| Complexity | Medium | High |
| Coupling | Tight | Loose |
| Tracking | Easy | Hard |
| Failure Handling | Centralized | Distributed |

**Our Implementation:** Orchestration (easier to understand and debug)

## Summary

This project demonstrates:
- ✅ Microservice communication (Feign Client, RabbitMQ)
- ✅ Distributed transactions (Saga Pattern)
- ✅ Resilience patterns (Circuit Breaker, Retry, Fallback)
- ✅ Event-driven architecture (RabbitMQ)
- ✅ Comprehensive testing (Unit, Integration)
- ✅ Transaction management (Local + Saga)

Perfect for interview preparation covering all microservices communication topics!

