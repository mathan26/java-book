package com.example.inventoryservice.config;

import com.example.inventoryservice.entity.Product;
import com.example.inventoryservice.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final ProductRepository productRepository;

    @Override
    public void run(String... args) {
        if (productRepository.count() == 0) {
            log.info("Initializing default products...");

            Product product1 = Product.builder()
                    .productName("Laptop")
                    .stockQuantity(100)
                    .reservedQuantity(0)
                    .build();

            Product product2 = Product.builder()
                    .productName("Smartphone")
                    .stockQuantity(200)
                    .reservedQuantity(0)
                    .build();

            Product product3 = Product.builder()
                    .productName("Tablet")
                    .stockQuantity(150)
                    .reservedQuantity(0)
                    .build();

            productRepository.save(product1);
            productRepository.save(product2);
            productRepository.save(product3);

            log.info("Default products initialized successfully");
        }
    }
}

