package com.example.orderservice.client;

import com.example.orderservice.dto.InventoryRequest;
import com.example.orderservice.dto.InventoryResponse;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@FeignClient(name = "inventory-service", url = "http://localhost:8083")
public interface InventoryServiceClient {

    @PostMapping("/api/inventory/reserve")
    @CircuitBreaker(name = "inventoryService", fallbackMethod = "reserveInventoryFallback")
    @Retry(name = "inventoryService")
    InventoryResponse reserveInventory(@RequestBody InventoryRequest request);

    @PutMapping("/api/inventory/release")
    @CircuitBreaker(name = "inventoryService", fallbackMethod = "releaseInventoryFallback")
    InventoryResponse releaseInventory(@RequestBody InventoryRequest request);

    default InventoryResponse reserveInventoryFallback(InventoryRequest request, Exception e) {
        return InventoryResponse.builder()
                .success(false)
                .message("Inventory service is unavailable: " + e.getMessage())
                .build();
    }

    default InventoryResponse releaseInventoryFallback(InventoryRequest request, Exception e) {
        return InventoryResponse.builder()
                .success(false)
                .message("Inventory service is unavailable: " + e.getMessage())
                .build();
    }
}

