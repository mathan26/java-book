package com.example.paymentservice.service;

import com.example.paymentservice.dto.PaymentRequest;
import com.example.paymentservice.dto.PaymentResponse;
import com.example.paymentservice.entity.Payment;
import com.example.paymentservice.entity.PaymentStatus;
import com.example.paymentservice.repository.PaymentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PaymentServiceTest {

    @Mock
    private PaymentRepository paymentRepository;

    @InjectMocks
    private PaymentService paymentService;

    private PaymentRequest paymentRequest;
    private Payment payment;

    @BeforeEach
    void setUp() {
        paymentRequest = new PaymentRequest();
        paymentRequest.setOrderId(1L);
        paymentRequest.setUserId(1L);
        paymentRequest.setAmount(BigDecimal.valueOf(1000));
        paymentRequest.setPaymentMethod("CREDIT_CARD");

        payment = Payment.builder()
                .id(1L)
                .orderId(1L)
                .userId(1L)
                .amount(BigDecimal.valueOf(1000))
                .status(PaymentStatus.COMPLETED)
                .transactionId("TXN123")
                .paymentMethod("CREDIT_CARD")
                .build();
    }

    @Test
    void testProcessPayment_Success() {
        // Given
        when(paymentRepository.findByOrderId(1L)).thenReturn(Optional.empty());
        when(paymentRepository.save(any(Payment.class))).thenReturn(payment);

        // When
        PaymentResponse response = paymentService.processPayment(paymentRequest);

        // Then
        assertNotNull(response);
        assertTrue(response.getSuccess());
        assertEquals("TXN123", response.getTransactionId());
        verify(paymentRepository, atLeast(2)).save(any(Payment.class));
    }

    @Test
    void testProcessPayment_AlreadyExists() {
        // Given
        when(paymentRepository.findByOrderId(1L)).thenReturn(Optional.of(payment));

        // When & Then
        assertThrows(Exception.class, () -> paymentService.processPayment(paymentRequest));
        verify(paymentRepository, never()).save(any(Payment.class));
    }

    @Test
    void testProcessPayment_AmountExceedsLimit() {
        // Given
        paymentRequest.setAmount(BigDecimal.valueOf(15000));
        when(paymentRepository.findByOrderId(1L)).thenReturn(Optional.empty());
        when(paymentRepository.save(any(Payment.class))).thenReturn(payment);

        // When & Then
        assertThrows(Exception.class, () -> paymentService.processPayment(paymentRequest));
    }

    @Test
    void testRefundPayment_Success() {
        // Given
        when(paymentRepository.findByOrderId(1L)).thenReturn(Optional.of(payment));
        when(paymentRepository.save(any(Payment.class))).thenReturn(payment);

        // When
        PaymentResponse response = paymentService.refundPayment(1L);

        // Then
        assertNotNull(response);
        assertTrue(response.getSuccess());
        assertEquals(PaymentStatus.REFUNDED, payment.getStatus());
        verify(paymentRepository, times(1)).save(any(Payment.class));
    }
}

