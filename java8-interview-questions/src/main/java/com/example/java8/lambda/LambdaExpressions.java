package com.example.java8.lambda;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Lambda Expressions Examples
 * 
 * Lambda expressions provide a way to represent anonymous functions
 * Syntax: (parameters) -> expression or (parameters) -> { statements; }
 */
public class LambdaExpressions {
    
    public static void main(String[] args) {
        System.out.println("=== Lambda Expressions Examples ===\n");
        
        // Example 1: Simple Lambda Expression
        example1_SimpleLambda();
        
        // Example 2: Lambda with Multiple Parameters
        example2_MultipleParameters();
        
        // Example 3: Lambda with Collections
        example3_Collections();
        
        // Example 4: Lambda with Runnable
        example4_Runnable();
        
        // Example 5: Lambda with Comparator
        example5_Comparator();
    }
    
    // Example 1: Simple Lambda Expression
    private static void example1_SimpleLambda() {
        System.out.println("Example 1: Simple Lambda Expression");
        System.out.println("-----------------------------------");
        
        // Old way (Anonymous inner class)
        Runnable oldWay = new Runnable() {
            @Override
            public void run() {
                System.out.println("Hello from anonymous class");
            }
        };
        
        // New way (Lambda expression)
        Runnable newWay = () -> System.out.println("Hello from lambda");
        
        System.out.print("Old way: ");
        oldWay.run();
        System.out.print("New way: ");
        newWay.run();
        System.out.println();
    }
    
    // Example 2: Lambda with Multiple Parameters
    private static void example2_MultipleParameters() {
        System.out.println("Example 2: Lambda with Multiple Parameters");
        System.out.println("------------------------------------------");
        
        // Lambda with two parameters
        MathOperation add = (a, b) -> a + b;
        MathOperation multiply = (a, b) -> a * b;
        MathOperation subtract = (a, b) -> a - b;
        MathOperation divide = (a, b) -> a / b;
        
        System.out.println("10 + 5 = " + add.operation(10, 5));
        System.out.println("10 * 5 = " + multiply.operation(10, 5));
        System.out.println("10 - 5 = " + subtract.operation(10, 5));
        System.out.println("10 / 5 = " + divide.operation(10, 5));
        System.out.println();
    }
    
    // Example 3: Lambda with Collections
    private static void example3_Collections() {
        System.out.println("Example 3: Lambda with Collections");
        System.out.println("-----------------------------------");
        
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "Diana");
        
        System.out.println("Original list: " + names);
        
        // Using lambda to iterate
        System.out.print("Using lambda forEach: ");
        names.forEach(name -> System.out.print(name + " "));
        System.out.println();
        
        // Using method reference
        System.out.print("Using method reference: ");
        names.forEach(System.out::print);
        System.out.println("\n");
    }
    
    // Example 4: Lambda with Runnable
    private static void example4_Runnable() {
        System.out.println("Example 4: Lambda with Runnable");
        System.out.println("-------------------------------");
        
        // Creating threads with lambda
        Thread thread1 = new Thread(() -> {
            System.out.println("Thread 1 is running");
        });
        
        Thread thread2 = new Thread(() -> System.out.println("Thread 2 is running"));
        
        thread1.start();
        thread2.start();
        
        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();
    }
    
    // Example 5: Lambda with Comparator
    private static void example5_Comparator() {
        System.out.println("Example 5: Lambda with Comparator");
        System.out.println("----------------------------------");
        
        List<Integer> numbers = Arrays.asList(5, 2, 8, 1, 9, 3);
        System.out.println("Original list: " + numbers);
        
        // Sort in ascending order using lambda
        Collections.sort(numbers, (a, b) -> a.compareTo(b));
        System.out.println("Sorted ascending: " + numbers);
        
        // Sort in descending order using lambda
        Collections.sort(numbers, (a, b) -> b.compareTo(a));
        System.out.println("Sorted descending: " + numbers);
        
        // Using Comparator.comparing (Java 8)
        List<String> names = Arrays.asList("John", "Alice", "Bob", "Charlie");
        System.out.println("Original names: " + names);
        names.sort(Comparator.comparing(String::length));
        System.out.println("Sorted by length: " + names);
        System.out.println();
    }
    
    // Functional interface for math operations
    @FunctionalInterface
    interface MathOperation {
        int operation(int a, int b);
    }
}

