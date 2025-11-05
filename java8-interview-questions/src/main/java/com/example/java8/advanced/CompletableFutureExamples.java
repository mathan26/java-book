package com.example.java8.advanced;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/**
 * CompletableFuture Examples
 * 
 * CompletableFuture provides a way to write asynchronous, non-blocking code
 * Represents a future result of an asynchronous computation
 */
public class CompletableFutureExamples {
    
    public static void main(String[] args) {
        System.out.println("=== CompletableFuture Examples ===\n");
        
        try {
            // Example 1: Basic CompletableFuture
            example1_BasicCompletableFuture();
            
            // Example 2: Chaining Operations
            example2_ChainingOperations();
            
            // Example 3: Combining Futures
            example3_CombiningFutures();
            
            // Example 4: Error Handling
            example4_ErrorHandling();
            
            // Example 5: Real-world Example
            example5_RealWorldExample();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    // Example 1: Basic CompletableFuture
    private static void example1_BasicCompletableFuture() throws ExecutionException, InterruptedException {
        System.out.println("Example 1: Basic CompletableFuture");
        System.out.println("----------------------------------");
        
        // Create and complete a future
        CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return "Hello from CompletableFuture";
        });
        
        System.out.println("Future created, waiting for result...");
        String result = future.get();
        System.out.println("Result: " + result);
        System.out.println();
    }
    
    // Example 2: Chaining Operations
    private static void example2_ChainingOperations() throws ExecutionException, InterruptedException {
        System.out.println("Example 2: Chaining Operations");
        System.out.println("-----------------------------");
        
        CompletableFuture<String> future = CompletableFuture
            .supplyAsync(() -> "Hello")
            .thenApply(s -> s + " World")
            .thenApply(String::toUpperCase);
        
        System.out.println("Chained result: " + future.get());
        
        // Using thenAccept (consumer)
        CompletableFuture.supplyAsync(() -> "Hello")
            .thenApply(s -> s + " World")
            .thenAccept(System.out::println);
        
        Thread.sleep(100);
        System.out.println();
    }
    
    // Example 3: Combining Futures
    private static void example3_CombiningFutures() throws ExecutionException, InterruptedException {
        System.out.println("Example 3: Combining Futures");
        System.out.println("----------------------------");
        
        CompletableFuture<String> future1 = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return "Hello";
        });
        
        CompletableFuture<String> future2 = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return "World";
        });
        
        // Combine both futures
        CompletableFuture<String> combined = future1
            .thenCombine(future2, (s1, s2) -> s1 + " " + s2);
        
        System.out.println("Combined result: " + combined.get());
        System.out.println();
    }
    
    // Example 4: Error Handling
    private static void example4_ErrorHandling() {
        System.out.println("Example 4: Error Handling");
        System.out.println("-------------------------");
        
        CompletableFuture<String> future = CompletableFuture
            .supplyAsync(() -> {
                if (true) {
                    throw new RuntimeException("Error occurred");
                }
                return "Success";
            })
            .exceptionally(ex -> "Error handled: " + ex.getMessage());
        
        try {
            System.out.println("Result: " + future.get());
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println();
    }
    
    // Example 5: Real-world Example
    private static void example5_RealWorldExample() throws ExecutionException, InterruptedException {
        System.out.println("Example 5: Real-world Example");
        System.out.println("-----------------------------");
        
        // Simulate fetching data from multiple sources
        CompletableFuture<String> userData = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return "User Data";
        });
        
        CompletableFuture<String> productData = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return "Product Data";
        });
        
        // Combine both results
        CompletableFuture<String> combined = userData
            .thenCombine(productData, (user, product) -> 
                "Combined: " + user + " + " + product);
        
        System.out.println("Combined result: " + combined.get());
        System.out.println();
    }
}

