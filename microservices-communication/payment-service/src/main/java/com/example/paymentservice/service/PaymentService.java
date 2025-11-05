package com.example.paymentservice.service;

import com.example.paymentservice.dto.PaymentRequest;
import com.example.paymentservice.dto.PaymentResponse;
import com.example.paymentservice.entity.Payment;
import com.example.paymentservice.entity.PaymentStatus;
import com.example.paymentservice.exception.PaymentProcessingException;
import com.example.paymentservice.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;

    @Transactional
    public PaymentResponse processPayment(PaymentRequest request) {
        log.info("Processing payment for order: {}", request.getOrderId());

        // Check if payment already exists
        paymentRepository.findByOrderId(request.getOrderId())
                .ifPresent(payment -> {
                    throw new PaymentProcessingException("Payment already exists for order: " + request.getOrderId());
                });

        // Simulate payment processing
        Payment payment = Payment.builder()
                .orderId(request.getOrderId())
                .userId(request.getUserId())
                .amount(request.getAmount())
                .paymentMethod(request.getPaymentMethod() != null ? request.getPaymentMethod() : "CREDIT_CARD")
                .status(PaymentStatus.PROCESSING)
                .build();

        payment = paymentRepository.save(payment);

        // Simulate payment gateway processing
        boolean paymentSuccessful = simulatePaymentGateway(request.getAmount());

        if (paymentSuccessful) {
            payment.setStatus(PaymentStatus.COMPLETED);
            log.info("Payment completed successfully for order: {}", request.getOrderId());
        } else {
            payment.setStatus(PaymentStatus.FAILED);
            log.error("Payment failed for order: {}", request.getOrderId());
            paymentRepository.save(payment);
            throw new PaymentProcessingException("Payment processing failed");
        }

        payment = paymentRepository.save(payment);

        return PaymentResponse.builder()
                .success(true)
                .message("Payment processed successfully")
                .transactionId(payment.getTransactionId())
                .orderId(payment.getOrderId())
                .paymentId(payment.getId())
                .build();
    }

    @Transactional
    public PaymentResponse refundPayment(Long orderId) {
        log.info("Processing refund for order: {}", orderId);

        Payment payment = paymentRepository.findByOrderId(orderId)
                .orElseThrow(() -> new PaymentProcessingException("Payment not found for order: " + orderId));

        if (payment.getStatus() != PaymentStatus.COMPLETED) {
            throw new PaymentProcessingException("Cannot refund payment that is not completed");
        }

        payment.setStatus(PaymentStatus.REFUNDED);
        payment = paymentRepository.save(payment);

        log.info("Refund processed successfully for order: {}", orderId);

        return PaymentResponse.builder()
                .success(true)
                .message("Refund processed successfully")
                .transactionId(payment.getTransactionId())
                .orderId(payment.getOrderId())
                .paymentId(payment.getId())
                .build();
    }

    private boolean simulatePaymentGateway(BigDecimal amount) {
        // Simulate payment gateway response
        // In real scenario, this would call external payment gateway
        // For demo: reject payments over 10000
        if (amount.compareTo(new BigDecimal("10000")) > 0) {
            log.warn("Payment amount exceeds limit: {}", amount);
            return false;
        }
        return true;
    }

    public PaymentResponse getPaymentByOrderId(Long orderId) {
        Payment payment = paymentRepository.findByOrderId(orderId)
                .orElseThrow(() -> new PaymentProcessingException("Payment not found for order: " + orderId));

        return PaymentResponse.builder()
                .success(true)
                .message("Payment retrieved successfully")
                .transactionId(payment.getTransactionId())
                .orderId(payment.getOrderId())
                .paymentId(payment.getId())
                .build();
    }
}

