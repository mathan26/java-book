package com.example.inventoryservice.service;

import com.example.inventoryservice.dto.InventoryItemRequest;
import com.example.inventoryservice.dto.InventoryRequest;
import com.example.inventoryservice.dto.InventoryResponse;
import com.example.inventoryservice.entity.InventoryReservation;
import com.example.inventoryservice.entity.Product;
import com.example.inventoryservice.entity.ReservationStatus;
import com.example.inventoryservice.exception.InsufficientStockException;
import com.example.inventoryservice.repository.InventoryReservationRepository;
import com.example.inventoryservice.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class InventoryService {

    private final ProductRepository productRepository;
    private final InventoryReservationRepository reservationRepository;

    @Transactional
    public InventoryResponse reserveInventory(InventoryRequest request) {
        log.info("Reserving inventory for order: {}", request.getOrderId());

        for (InventoryItemRequest itemRequest : request.getItems()) {
            Product product = productRepository.findById(itemRequest.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found: " + itemRequest.getProductId()));

            // Check available quantity
            Integer availableQuantity = product.getAvailableQuantity();
            if (availableQuantity < itemRequest.getQuantity()) {
                log.error("Insufficient stock for product: {}. Available: {}, Requested: {}",
                        product.getId(), availableQuantity, itemRequest.getQuantity());
                throw new InsufficientStockException(
                        String.format("Insufficient stock for product %s. Available: %d, Requested: %d",
                                product.getId(), availableQuantity, itemRequest.getQuantity()));
            }

            // Reserve inventory
            product.setReservedQuantity(product.getReservedQuantity() + itemRequest.getQuantity());
            productRepository.save(product);

            // Create reservation record
            InventoryReservation reservation = InventoryReservation.builder()
                    .orderId(request.getOrderId())
                    .productId(itemRequest.getProductId())
                    .quantity(itemRequest.getQuantity())
                    .status(ReservationStatus.RESERVED)
                    .build();
            reservationRepository.save(reservation);

            log.info("Reserved {} units of product {} for order {}", 
                    itemRequest.getQuantity(), itemRequest.getProductId(), request.getOrderId());
        }

        log.info("Inventory reserved successfully for order: {}", request.getOrderId());
        return InventoryResponse.builder()
                .success(true)
                .message("Inventory reserved successfully")
                .orderId(request.getOrderId())
                .build();
    }

    @Transactional
    public InventoryResponse releaseInventory(InventoryRequest request) {
        log.info("Releasing inventory for order: {}", request.getOrderId());

        List<InventoryReservation> reservations = reservationRepository
                .findByOrderIdAndStatus(request.getOrderId(), ReservationStatus.RESERVED);

        for (InventoryReservation reservation : reservations) {
            Product product = productRepository.findById(reservation.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found: " + reservation.getProductId()));

            // Release reserved quantity
            product.setReservedQuantity(product.getReservedQuantity() - reservation.getQuantity());
            productRepository.save(product);

            // Update reservation status
            reservation.setStatus(ReservationStatus.RELEASED);
            reservationRepository.save(reservation);

            log.info("Released {} units of product {} for order {}",
                    reservation.getQuantity(), reservation.getProductId(), request.getOrderId());
        }

        log.info("Inventory released successfully for order: {}", request.getOrderId());
        return InventoryResponse.builder()
                .success(true)
                .message("Inventory released successfully")
                .orderId(request.getOrderId())
                .build();
    }

    @Transactional
    public InventoryResponse confirmInventory(Long orderId) {
        log.info("Confirming inventory for order: {}", orderId);

        List<InventoryReservation> reservations = reservationRepository
                .findByOrderIdAndStatus(orderId, ReservationStatus.RESERVED);

        for (InventoryReservation reservation : reservations) {
            Product product = productRepository.findById(reservation.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found: " + reservation.getProductId()));

            // Deduct from stock
            product.setStockQuantity(product.getStockQuantity() - reservation.getQuantity());
            product.setReservedQuantity(product.getReservedQuantity() - reservation.getQuantity());
            productRepository.save(product);

            // Update reservation status
            reservation.setStatus(ReservationStatus.CONFIRMED);
            reservationRepository.save(reservation);

            log.info("Confirmed {} units of product {} for order {}",
                    reservation.getQuantity(), reservation.getProductId(), orderId);
        }

        log.info("Inventory confirmed successfully for order: {}", orderId);
        return InventoryResponse.builder()
                .success(true)
                .message("Inventory confirmed successfully")
                .orderId(orderId)
                .build();
    }

    public Product getProduct(Long productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found: " + productId));
    }
}

