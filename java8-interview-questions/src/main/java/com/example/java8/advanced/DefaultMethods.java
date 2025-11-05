package com.example.java8.advanced;

import java.util.ArrayList;
import java.util.List;

/**
 * Default Methods Examples
 * 
 * Java 8 allows interfaces to have default methods
 * Provides backward compatibility when adding new methods to interfaces
 */
public class DefaultMethods {
    
    public static void main(String[] args) {
        System.out.println("=== Default Methods Examples ===\n");
        
        // Example 1: Interface with Default Method
        example1_InterfaceWithDefaultMethod();
        
        // Example 2: Multiple Default Methods
        example2_MultipleDefaultMethods();
        
        // Example 3: Overriding Default Methods
        example3_OverridingDefaultMethods();
        
        // Example 4: Default Methods in Collections
        example4_DefaultMethodsInCollections();
    }
    
    // Example 1: Interface with Default Method
    private static void example1_InterfaceWithDefaultMethod() {
        System.out.println("Example 1: Interface with Default Method");
        System.out.println("-----------------------------------------");
        
        Calculator calculator = new BasicCalculator();
        System.out.println("Add: " + calculator.add(10, 5));
        System.out.println("Multiply: " + calculator.multiply(10, 5));
        System.out.println("Subtract: " + calculator.subtract(10, 5));
        System.out.println();
    }
    
    // Example 2: Multiple Default Methods
    private static void example2_MultipleDefaultMethods() {
        System.out.println("Example 2: Multiple Default Methods");
        System.out.println("----------------------------------");
        
        Vehicle car = new Car();
        car.start();
        car.stop();
        System.out.println();
    }
    
    // Example 3: Overriding Default Methods
    private static void example3_OverridingDefaultMethods() {
        System.out.println("Example 3: Overriding Default Methods");
        System.out.println("--------------------------------------");
        
        Vehicle truck = new Truck();
        truck.start();
        truck.stop();
        System.out.println();
    }
    
    // Example 4: Default Methods in Collections
    private static void example4_DefaultMethodsInCollections() {
        System.out.println("Example 4: Default Methods in Collections");
        System.out.println("----------------------------------------");
        
        List<String> names = new ArrayList<>();
        names.add("Alice");
        names.add("Bob");
        names.add("Charlie");
        
        // Using forEach (default method in Iterable)
        System.out.println("Using forEach:");
        names.forEach(name -> System.out.println("  - " + name));
        
        // Using removeIf (default method in Collection)
        names.removeIf(name -> name.startsWith("B"));
        System.out.println("\nAfter removeIf (names starting with 'B'):");
        names.forEach(name -> System.out.println("  - " + name));
        System.out.println();
    }
    
    // Interface with default method
    interface Calculator {
        int add(int a, int b);
        
        default int multiply(int a, int b) {
            return a * b;
        }
        
        default int subtract(int a, int b) {
            return a - b;
        }
    }
    
    // Implementation
    static class BasicCalculator implements Calculator {
        @Override
        public int add(int a, int b) {
            return a + b;
        }
    }
    
    // Vehicle interface with default methods
    interface Vehicle {
        default void start() {
            System.out.println("Vehicle starting...");
        }
        
        default void stop() {
            System.out.println("Vehicle stopping...");
        }
    }
    
    // Car implementing Vehicle
    static class Car implements Vehicle {
        @Override
        public void start() {
            System.out.println("Car engine starting...");
        }
    }
    
    // Truck overriding default method
    static class Truck implements Vehicle {
        @Override
        public void start() {
            System.out.println("Truck engine starting...");
        }
        
        @Override
        public void stop() {
            System.out.println("Truck engine stopping...");
        }
    }
}

