package com.example.paymentservice.controller;

import com.example.paymentservice.dto.PaymentRequest;
import com.example.paymentservice.dto.PaymentResponse;
import com.example.paymentservice.service.PaymentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
@Tag(name = "Payments", description = "Payment management APIs")
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/process")
    @Operation(summary = "Process payment", description = "Process payment for an order")
    public ResponseEntity<Map<String, Object>> processPayment(@Valid @RequestBody PaymentRequest request) {
        PaymentResponse response = paymentService.processPayment(request);
        Map<String, Object> result = Map.of(
                "success", response.getSuccess(),
                "message", response.getMessage(),
                "data", response,
                "timestamp", java.time.LocalDateTime.now()
        );
        return ResponseEntity.ok(result);
    }

    @PostMapping("/refund/{orderId}")
    @Operation(summary = "Refund payment", description = "Refund payment for an order")
    public ResponseEntity<Map<String, Object>> refundPayment(@PathVariable Long orderId) {
        PaymentResponse response = paymentService.refundPayment(orderId);
        Map<String, Object> result = Map.of(
                "success", response.getSuccess(),
                "message", response.getMessage(),
                "data", response,
                "timestamp", java.time.LocalDateTime.now()
        );
        return ResponseEntity.ok(result);
    }

    @GetMapping("/order/{orderId}")
    @Operation(summary = "Get payment by order ID", description = "Retrieve payment information for an order")
    public ResponseEntity<Map<String, Object>> getPaymentByOrderId(@PathVariable Long orderId) {
        PaymentResponse response = paymentService.getPaymentByOrderId(orderId);
        Map<String, Object> result = Map.of(
                "success", response.getSuccess(),
                "data", response,
                "timestamp", java.time.LocalDateTime.now()
        );
        return ResponseEntity.ok(result);
    }
}

