package com.example.orderservice.service;

import com.example.orderservice.client.InventoryServiceClient;
import com.example.orderservice.client.PaymentServiceClient;
import com.example.orderservice.dto.*;
import com.example.orderservice.entity.Order;
import com.example.orderservice.entity.OrderStatus;
import com.example.orderservice.repository.OrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SagaOrchestratorTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private PaymentServiceClient paymentServiceClient;

    @Mock
    private InventoryServiceClient inventoryServiceClient;

    @InjectMocks
    private SagaOrchestrator sagaOrchestrator;

    private Order order;

    @BeforeEach
    void setUp() {
        order = Order.builder()
                .id(1L)
                .userId(1L)
                .totalAmount(BigDecimal.valueOf(1000))
                .status(OrderStatus.PENDING)
                .build();
    }

    @Test
    void testProcessOrder_Success() {
        // Given
        InventoryResponse inventoryResponse = InventoryResponse.builder()
                .success(true)
                .message("Inventory reserved")
                .orderId(1L)
                .build();

        PaymentResponse paymentResponse = PaymentResponse.builder()
                .success(true)
                .message("Payment processed")
                .transactionId("TXN123")
                .orderId(1L)
                .build();

        when(inventoryServiceClient.reserveInventory(any(InventoryRequest.class)))
                .thenReturn(inventoryResponse);
        when(paymentServiceClient.processPayment(any(PaymentRequest.class)))
                .thenReturn(paymentResponse);
        when(orderRepository.save(any(Order.class))).thenReturn(order);

        // When
        sagaOrchestrator.processOrder(order);

        // Then
        verify(inventoryServiceClient, times(1)).reserveInventory(any(InventoryRequest.class));
        verify(paymentServiceClient, times(1)).processPayment(any(PaymentRequest.class));
        verify(orderRepository, times(1)).save(any(Order.class));
        assertEquals(OrderStatus.CONFIRMED, order.getStatus());
    }

    @Test
    void testProcessOrder_InventoryReservationFailed() {
        // Given
        InventoryResponse inventoryResponse = InventoryResponse.builder()
                .success(false)
                .message("Insufficient stock")
                .orderId(1L)
                .build();

        when(inventoryServiceClient.reserveInventory(any(InventoryRequest.class)))
                .thenReturn(inventoryResponse);
        when(orderRepository.save(any(Order.class))).thenReturn(order);

        // When & Then
        assertThrows(RuntimeException.class, () -> sagaOrchestrator.processOrder(order));
        verify(inventoryServiceClient, times(1)).reserveInventory(any(InventoryRequest.class));
        verify(paymentServiceClient, never()).processPayment(any(PaymentRequest.class));
        assertEquals(OrderStatus.FAILED, order.getStatus());
    }

    @Test
    void testProcessOrder_PaymentFailed() {
        // Given
        InventoryResponse inventoryResponse = InventoryResponse.builder()
                .success(true)
                .message("Inventory reserved")
                .orderId(1L)
                .build();

        PaymentResponse paymentResponse = PaymentResponse.builder()
                .success(false)
                .message("Payment failed")
                .orderId(1L)
                .build();

        when(inventoryServiceClient.reserveInventory(any(InventoryRequest.class)))
                .thenReturn(inventoryResponse);
        when(paymentServiceClient.processPayment(any(PaymentRequest.class)))
                .thenReturn(paymentResponse);
        when(inventoryServiceClient.releaseInventory(any(InventoryRequest.class)))
                .thenReturn(InventoryResponse.builder().success(true).build());
        when(orderRepository.save(any(Order.class))).thenReturn(order);

        // When & Then
        assertThrows(RuntimeException.class, () -> sagaOrchestrator.processOrder(order));
        verify(inventoryServiceClient, times(1)).reserveInventory(any(InventoryRequest.class));
        verify(paymentServiceClient, times(1)).processPayment(any(PaymentRequest.class));
        verify(inventoryServiceClient, times(1)).releaseInventory(any(InventoryRequest.class)); // Compensation
        assertEquals(OrderStatus.FAILED, order.getStatus());
    }
}

