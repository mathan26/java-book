package com.example.inventoryservice.controller;

import com.example.inventoryservice.dto.InventoryRequest;
import com.example.inventoryservice.dto.InventoryResponse;
import com.example.inventoryservice.service.InventoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
@Tag(name = "Inventory", description = "Inventory management APIs")
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping("/reserve")
    @Operation(summary = "Reserve inventory", description = "Reserve inventory for an order")
    public ResponseEntity<Map<String, Object>> reserveInventory(@Valid @RequestBody InventoryRequest request) {
        InventoryResponse response = inventoryService.reserveInventory(request);
        Map<String, Object> result = Map.of(
                "success", response.getSuccess(),
                "message", response.getMessage(),
                "data", response,
                "timestamp", java.time.LocalDateTime.now()
        );
        return ResponseEntity.ok(result);
    }

    @PutMapping("/release")
    @Operation(summary = "Release inventory", description = "Release reserved inventory")
    public ResponseEntity<Map<String, Object>> releaseInventory(@Valid @RequestBody InventoryRequest request) {
        InventoryResponse response = inventoryService.releaseInventory(request);
        Map<String, Object> result = Map.of(
                "success", response.getSuccess(),
                "message", response.getMessage(),
                "data", response,
                "timestamp", java.time.LocalDateTime.now()
        );
        return ResponseEntity.ok(result);
    }

    @PostMapping("/confirm/{orderId}")
    @Operation(summary = "Confirm inventory", description = "Confirm inventory reservation and deduct from stock")
    public ResponseEntity<Map<String, Object>> confirmInventory(@PathVariable Long orderId) {
        InventoryResponse response = inventoryService.confirmInventory(orderId);
        Map<String, Object> result = Map.of(
                "success", response.getSuccess(),
                "message", response.getMessage(),
                "data", response,
                "timestamp", java.time.LocalDateTime.now()
        );
        return ResponseEntity.ok(result);
    }
}

