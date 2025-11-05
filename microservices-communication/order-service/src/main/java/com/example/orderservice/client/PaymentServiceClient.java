package com.example.orderservice.client;

import com.example.orderservice.dto.PaymentRequest;
import com.example.orderservice.dto.PaymentResponse;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "payment-service", url = "http://localhost:8082")
public interface PaymentServiceClient {

    @PostMapping("/api/payments/process")
    @CircuitBreaker(name = "paymentService", fallbackMethod = "processPaymentFallback")
    @Retry(name = "paymentService")
    PaymentResponse processPayment(@RequestBody PaymentRequest request);

    default PaymentResponse processPaymentFallback(PaymentRequest request, Exception e) {
        return PaymentResponse.builder()
                .success(false)
                .message("Payment service is unavailable: " + e.getMessage())
                .build();
    }
}

