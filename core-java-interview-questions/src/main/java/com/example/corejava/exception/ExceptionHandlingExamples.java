package com.example.corejava.exception;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/**
 * Exception Handling Examples
 * 
 * Demonstrates exception handling:
 * - Checked vs Unchecked exceptions
 * - Try-catch-finally
 * - Try-with-resources
 * - Custom exceptions
 * - Exception hierarchy
 * - Multiple catch blocks
 * - Exception propagation
 */
public class ExceptionHandlingExamples {
    
    public static void main(String[] args) {
        System.out.println("=== Exception Handling Examples ===\n");
        
        // Example 1: Checked vs Unchecked exceptions
        example1_CheckedVsUnchecked();
        
        // Example 2: Try-catch-finally
        example2_TryCatchFinally();
        
        // Example 3: Multiple catch blocks
        example3_MultipleCatch();
        
        // Example 4: Try-with-resources
        example4_TryWithResources();
        
        // Example 5: Custom exception
        example5_CustomException();
        
        // Example 6: Exception propagation
        example6_ExceptionPropagation();
        
        // Example 7: Exception hierarchy
        example7_ExceptionHierarchy();
    }
    
    /**
     * Example 1: Checked vs Unchecked exceptions
     */
    private static void example1_CheckedVsUnchecked() {
        System.out.println("Example 1: Checked vs Unchecked Exceptions");
        System.out.println("-------------------------------------------");
        
        // Unchecked exception (RuntimeException) - No need to handle
        try {
            int result = 10 / 0; // ArithmeticException
        } catch (ArithmeticException e) {
            System.out.println("Caught ArithmeticException: " + e.getMessage());
        }
        
        // Checked exception - Must handle or declare
        try {
            throwCheckedException();
        } catch (IOException e) {
            System.out.println("Caught IOException: " + e.getMessage());
        }
        
        // NullPointerException (Unchecked)
        try {
            String str = null;
            int length = str.length(); // NullPointerException
        } catch (NullPointerException e) {
            System.out.println("Caught NullPointerException: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    /**
     * Example 2: Try-catch-finally
     */
    private static void example2_TryCatchFinally() {
        System.out.println("Example 2: Try-Catch-Finally");
        System.out.println("---------------------------");
        
        try {
            System.out.println("Inside try block");
            int result = 10 / 2;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Caught exception: " + e.getMessage());
        } finally {
            System.out.println("Finally block always executes");
        }
        
        System.out.println();
    }
    
    /**
     * Example 3: Multiple catch blocks
     */
    private static void example3_MultipleCatch() {
        System.out.println("Example 3: Multiple Catch Blocks");
        System.out.println("-------------------------------");
        
        try {
            int[] array = {1, 2, 3};
            System.out.println(array[5]); // ArrayIndexOutOfBoundsException
            String str = null;
            str.length(); // NullPointerException
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught ArrayIndexOutOfBoundsException: " + e.getMessage());
        } catch (NullPointerException e) {
            System.out.println("Caught NullPointerException: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Caught general Exception: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    /**
     * Example 4: Try-with-resources (Java 7+)
     */
    private static void example4_TryWithResources() {
        System.out.println("Example 4: Try-With-Resources");
        System.out.println("-----------------------------");
        
        // Try-with-resources automatically closes resources
        try (MyResource resource = new MyResource()) {
            resource.doSomething();
        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        }
        // Resource is automatically closed here
        
        System.out.println();
    }
    
    /**
     * Example 5: Custom exception
     */
    private static void example5_CustomException() {
        System.out.println("Example 5: Custom Exception");
        System.out.println("---------------------------");
        
        try {
            validateAge(15);
        } catch (InvalidAgeException e) {
            System.out.println("Caught custom exception: " + e.getMessage());
        }
        
        try {
            validateAge(25);
            System.out.println("Age is valid");
        } catch (InvalidAgeException e) {
            System.out.println("Caught custom exception: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    /**
     * Example 6: Exception propagation
     */
    private static void example6_ExceptionPropagation() {
        System.out.println("Example 6: Exception Propagation");
        System.out.println("--------------------------------");
        
        try {
            method1();
        } catch (Exception e) {
            System.out.println("Caught in main: " + e.getMessage());
            System.out.println("Stack trace:");
            e.printStackTrace();
        }
        
        System.out.println();
    }
    
    /**
     * Example 7: Exception hierarchy
     */
    private static void example7_ExceptionHierarchy() {
        System.out.println("Example 7: Exception Hierarchy");
        System.out.println("------------------------------");
        
        try {
            throw new RuntimeException("Runtime exception");
        } catch (Exception e) {
            System.out.println("Caught Exception: " + e.getClass().getSimpleName());
            System.out.println("Is RuntimeException? " + (e instanceof RuntimeException));
            System.out.println("Is Throwable? " + (e instanceof Throwable));
        }
        
        System.out.println("\nException Hierarchy:");
        System.out.println("Throwable");
        System.out.println("  ├── Error");
        System.out.println("  └── Exception");
        System.out.println("      ├── RuntimeException (Unchecked)");
        System.out.println("      └── Checked Exceptions (IOException, etc.)");
        
        System.out.println();
    }
    
    // ==================== Supporting Methods ====================
    
    private static void throwCheckedException() throws IOException {
        throw new IOException("This is a checked exception");
    }
    
    private static void validateAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be at least 18");
        }
    }
    
    private static void method1() throws Exception {
        method2();
    }
    
    private static void method2() throws Exception {
        method3();
    }
    
    private static void method3() throws Exception {
        throw new Exception("Exception from method3");
    }
    
    // ==================== Supporting Classes ====================
    
    /**
     * Custom exception class
     */
    static class InvalidAgeException extends Exception {
        public InvalidAgeException(String message) {
            super(message);
        }
    }
    
    /**
     * Resource class implementing AutoCloseable
     */
    static class MyResource implements AutoCloseable {
        public void doSomething() {
            System.out.println("Resource is being used");
        }
        
        @Override
        public void close() {
            System.out.println("Resource is being closed");
        }
    }
}

