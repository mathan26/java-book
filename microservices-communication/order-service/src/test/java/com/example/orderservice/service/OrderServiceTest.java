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
import org.springframework.amqp.rabbit.core.RabbitTemplate;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private PaymentServiceClient paymentServiceClient;

    @Mock
    private InventoryServiceClient inventoryServiceClient;

    @Mock
    private RabbitTemplate rabbitTemplate;

    @Mock
    private SagaOrchestrator sagaOrchestrator;

    @Mock
    private OrderEventPublisher orderEventPublisher;

    @InjectMocks
    private OrderService orderService;

    private OrderRequest orderRequest;
    private Order order;

    @BeforeEach
    void setUp() {
        orderRequest = new OrderRequest();
        orderRequest.setUserId(1L);
        orderRequest.setItems(Arrays.asList(
                createOrderItemRequest(1L, "Laptop", 1, BigDecimal.valueOf(1000)),
                createOrderItemRequest(2L, "Smartphone", 2, BigDecimal.valueOf(500))
        ));

        order = Order.builder()
                .id(1L)
                .userId(1L)
                .totalAmount(BigDecimal.valueOf(2000))
                .status(OrderStatus.PENDING)
                .build();
    }

    private OrderItemRequest createOrderItemRequest(Long productId, String productName, 
                                                   Integer quantity, BigDecimal price) {
        OrderItemRequest item = new OrderItemRequest();
        item.setProductId(productId);
        item.setProductName(productName);
        item.setQuantity(quantity);
        item.setPrice(price);
        return item;
    }

    @Test
    void testCreateOrder_Success() {
        // Given
        when(orderRepository.save(any(Order.class))).thenReturn(order);
        doNothing().when(sagaOrchestrator).processOrder(any(Order.class));
        doNothing().when(orderEventPublisher).publishOrderEvent(anyString(), anyLong(), anyLong(), anyString());

        // When
        OrderResponse response = orderService.createOrder(orderRequest);

        // Then
        assertNotNull(response);
        assertEquals(1L, response.getId());
        verify(orderRepository, times(2)).save(any(Order.class));
        verify(sagaOrchestrator, times(1)).processOrder(any(Order.class));
        verify(orderEventPublisher, times(1)).publishOrderEvent(anyString(), anyLong(), anyLong(), anyString());
    }

    @Test
    void testCreateOrder_Failure() {
        // Given
        when(orderRepository.save(any(Order.class))).thenReturn(order);
        doThrow(new RuntimeException("Saga orchestration failed")).when(sagaOrchestrator).processOrder(any(Order.class));

        // When & Then
        assertThrows(OrderProcessingException.class, () -> orderService.createOrder(orderRequest));
        verify(orderRepository, times(2)).save(any(Order.class));
    }

    @Test
    void testGetOrderById_Success() {
        // Given
        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));

        // When
        OrderResponse response = orderService.getOrderById(1L);

        // Then
        assertNotNull(response);
        assertEquals(1L, response.getId());
        verify(orderRepository, times(1)).findById(1L);
    }

    @Test
    void testGetOrderById_NotFound() {
        // Given
        when(orderRepository.findById(1L)).thenReturn(Optional.empty());

        // When & Then
        assertThrows(RuntimeException.class, () -> orderService.getOrderById(1L));
    }

    @Test
    void testGetOrdersByUserId_Success() {
        // Given
        List<Order> orders = Arrays.asList(order);
        when(orderRepository.findByUserId(1L)).thenReturn(orders);

        // When
        List<OrderResponse> responses = orderService.getOrdersByUserId(1L);

        // Then
        assertNotNull(responses);
        assertEquals(1, responses.size());
        verify(orderRepository, times(1)).findByUserId(1L);
    }

    @Test
    void testCancelOrder_Success() {
        // Given
        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));
        when(inventoryServiceClient.releaseInventory(any(InventoryRequest.class)))
                .thenReturn(InventoryResponse.builder().success(true).build());

        // When
        orderService.cancelOrder(1L);

        // Then
        verify(orderRepository, times(2)).save(any(Order.class));
        verify(inventoryServiceClient, times(1)).releaseInventory(any(InventoryRequest.class));
    }
}

