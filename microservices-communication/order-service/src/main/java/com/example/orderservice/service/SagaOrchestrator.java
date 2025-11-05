package com.example.orderservice.service;

import com.example.orderservice.client.InventoryServiceClient;
import com.example.orderservice.client.PaymentServiceClient;
import com.example.orderservice.dto.*;
import com.example.orderservice.entity.Order;
import com.example.orderservice.entity.OrderStatus;
import com.example.orderservice.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Saga Orchestrator Pattern Implementation
 * Coordinates distributed transactions across multiple services
 * Implements compensation logic for rollback scenarios
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class SagaOrchestrator {

    private final OrderRepository orderRepository;
    private final PaymentServiceClient paymentServiceClient;
    private final InventoryServiceClient inventoryServiceClient;

    /**
     * Process order using Saga Pattern (Orchestration)
     * Step 1: Reserve Inventory
     * Step 2: Process Payment
     * Step 3: Confirm Order
     * If any step fails, compensate previous steps
     */
    @Transactional
    public void processOrder(Order order) {
        log.info("Starting Saga orchestration for order: {}", order.getId());

        try {
            // Step 1: Reserve Inventory
            log.info("Step 1: Reserving inventory for order: {}", order.getId());
            InventoryRequest inventoryRequest = buildInventoryRequest(order);
            InventoryResponse inventoryResponse = inventoryServiceClient.reserveInventory(inventoryRequest);

            if (!inventoryResponse.getSuccess()) {
                log.error("Inventory reservation failed for order: {}", order.getId());
                order.setStatus(OrderStatus.FAILED);
                orderRepository.save(order);
                throw new RuntimeException("Inventory reservation failed: " + inventoryResponse.getMessage());
            }

            log.info("Inventory reserved successfully for order: {}", order.getId());

            // Step 2: Process Payment
            log.info("Step 2: Processing payment for order: {}", order.getId());
            PaymentRequest paymentRequest = buildPaymentRequest(order);
            PaymentResponse paymentResponse = paymentServiceClient.processPayment(paymentRequest);

            if (!paymentResponse.getSuccess()) {
                log.error("Payment processing failed for order: {}", order.getId());
                // Compensate: Release inventory
                compensateInventory(order);
                order.setStatus(OrderStatus.FAILED);
                orderRepository.save(order);
                throw new RuntimeException("Payment processing failed: " + paymentResponse.getMessage());
            }

            log.info("Payment processed successfully for order: {}", order.getId());

            // Step 3: Confirm Order
            log.info("Step 3: Confirming order: {}", order.getId());
            order.setStatus(OrderStatus.CONFIRMED);
            orderRepository.save(order);

            log.info("Saga orchestration completed successfully for order: {}", order.getId());
            
            // Publish order confirmed event (if publisher is available)
            // This would be injected if needed

        } catch (Exception e) {
            log.error("Saga orchestration failed for order: {}", order.getId(), e);
            // Final compensation
            compensateOrder(order);
            throw e;
        }
    }

    private InventoryRequest buildInventoryRequest(Order order) {
        InventoryRequest request = new InventoryRequest();
        request.setOrderId(order.getId());
        request.setItems(order.getItems().stream()
                .map(item -> new InventoryItemRequest(item.getProductId(), item.getQuantity()))
                .collect(Collectors.toList()));
        return request;
    }

    private PaymentRequest buildPaymentRequest(Order order) {
        PaymentRequest request = new PaymentRequest();
        request.setOrderId(order.getId());
        request.setUserId(order.getUserId());
        request.setAmount(order.getTotalAmount());
        request.setPaymentMethod("CREDIT_CARD");
        return request;
    }

    /**
     * Compensation: Release reserved inventory
     */
    private void compensateInventory(Order order) {
        try {
            log.info("Compensating: Releasing inventory for order: {}", order.getId());
            InventoryRequest inventoryRequest = buildInventoryRequest(order);
            inventoryServiceClient.releaseInventory(inventoryRequest);
            log.info("Inventory released successfully for order: {}", order.getId());
        } catch (Exception e) {
            log.error("Failed to release inventory during compensation for order: {}", order.getId(), e);
        }
    }

    /**
     * Final compensation: Update order status to failed
     */
    private void compensateOrder(Order order) {
        try {
            order.setStatus(OrderStatus.FAILED);
            orderRepository.save(order);
            log.info("Order status updated to FAILED for order: {}", order.getId());
        } catch (Exception e) {
            log.error("Failed to update order status during compensation: {}", order.getId(), e);
        }
    }
}

