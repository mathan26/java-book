package com.example.java8.functional;

import java.util.Arrays;
import java.util.List;
import java.util.function.*;

/**
 * Functional Interfaces Examples
 * 
 * Java 8 provides several built-in functional interfaces:
 * - Predicate: Takes one argument, returns boolean
 * - Function: Takes one argument, returns result
 * - Consumer: Takes one argument, returns void
 * - Supplier: Takes no argument, returns result
 * - BiFunction, BiPredicate, etc.
 */
public class FunctionalInterfaces {
    
    public static void main(String[] args) {
        System.out.println("=== Functional Interfaces Examples ===\n");
        
        // Example 1: Predicate
        example1_Predicate();
        
        // Example 2: Function
        example2_Function();
        
        // Example 3: Consumer
        example3_Consumer();
        
        // Example 4: Supplier
        example4_Supplier();
        
        // Example 5: BiFunction
        example5_BiFunction();
        
        // Example 6: UnaryOperator and BinaryOperator
        example6_Operators();
        
        // Example 7: Method References
        example7_MethodReferences();
    }
    
    // Example 1: Predicate - Test conditions
    private static void example1_Predicate() {
        System.out.println("Example 1: Predicate");
        System.out.println("--------------------");
        
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        
        // Predicate to check if number is even
        Predicate<Integer> isEven = n -> n % 2 == 0;
        
        // Predicate to check if number is greater than 5
        Predicate<Integer> isGreaterThan5 = n -> n > 5;
        
        // Combined predicates
        Predicate<Integer> isEvenAndGreaterThan5 = isEven.and(isGreaterThan5);
        
        System.out.println("Numbers: " + numbers);
        System.out.println("Even numbers: " + 
            numbers.stream().filter(isEven).collect(java.util.stream.Collectors.toList()));
        System.out.println("Even and > 5: " + 
            numbers.stream().filter(isEvenAndGreaterThan5).collect(java.util.stream.Collectors.toList()));
        System.out.println();
    }
    
    // Example 2: Function - Transform data
    private static void example2_Function() {
        System.out.println("Example 2: Function");
        System.out.println("-------------------");
        
        List<String> names = Arrays.asList("john", "alice", "bob", "charlie");
        
        // Function to convert to uppercase
        Function<String, String> toUpperCase = String::toUpperCase;
        
        // Function to get length
        Function<String, Integer> getLength = String::length;
        
        // Compose functions
        Function<String, Integer> lengthAfterUpper = toUpperCase.andThen(getLength);
        
        System.out.println("Original names: " + names);
        System.out.println("Uppercase: " + 
            names.stream().map(toUpperCase).collect(java.util.stream.Collectors.toList()));
        System.out.println("Lengths: " + 
            names.stream().map(getLength).collect(java.util.stream.Collectors.toList()));
        System.out.println("Length after uppercase: " + 
            names.stream().map(lengthAfterUpper).collect(java.util.stream.Collectors.toList()));
        System.out.println();
    }
    
    // Example 3: Consumer - Perform side effects
    private static void example3_Consumer() {
        System.out.println("Example 3: Consumer");
        System.out.println("--------------------");
        
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        
        // Consumer to print
        Consumer<String> printName = name -> System.out.println("Name: " + name);
        
        // Consumer to print with prefix
        Consumer<String> printWithPrefix = name -> System.out.print("Hello, ");
        Consumer<String> printNameCombined = printWithPrefix.andThen(printName);
        
        System.out.println("Using Consumer:");
        names.forEach(printName);
        System.out.println();
    }
    
    // Example 4: Supplier - Generate values
    private static void example4_Supplier() {
        System.out.println("Example 4: Supplier");
        System.out.println("--------------------");
        
        // Supplier to generate random number
        Supplier<Double> randomSupplier = () -> Math.random() * 100;
        
        // Supplier to get current time
        Supplier<Long> timeSupplier = System::currentTimeMillis;
        
        System.out.println("Random number: " + randomSupplier.get());
        System.out.println("Current time: " + timeSupplier.get());
        System.out.println();
    }
    
    // Example 5: BiFunction - Two arguments, one result
    private static void example5_BiFunction() {
        System.out.println("Example 5: BiFunction");
        System.out.println("---------------------");
        
        // BiFunction to add two numbers
        BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;
        
        // BiFunction to multiply
        BiFunction<Integer, Integer, Integer> multiply = (a, b) -> a * b;
        
        // BiFunction to concatenate strings
        BiFunction<String, String, String> concat = (a, b) -> a + " " + b;
        
        System.out.println("10 + 5 = " + add.apply(10, 5));
        System.out.println("10 * 5 = " + multiply.apply(10, 5));
        System.out.println("Hello + World = " + concat.apply("Hello", "World"));
        System.out.println();
    }
    
    // Example 6: UnaryOperator and BinaryOperator
    private static void example6_Operators() {
        System.out.println("Example 6: UnaryOperator and BinaryOperator");
        System.out.println("------------------------------------------");
        
        // UnaryOperator - same type for input and output
        UnaryOperator<Integer> square = n -> n * n;
        UnaryOperator<String> toUpperCase = String::toUpperCase;
        
        // BinaryOperator - same type for both inputs and output
        BinaryOperator<Integer> add = (a, b) -> a + b;
        BinaryOperator<String> longest = (a, b) -> a.length() >= b.length() ? a : b;
        
        System.out.println("Square of 5: " + square.apply(5));
        System.out.println("Uppercase of 'hello': " + toUpperCase.apply("hello"));
        System.out.println("10 + 5 = " + add.apply(10, 5));
        System.out.println("Longest of 'Java' and 'Python': " + 
            longest.apply("Java", "Python"));
        System.out.println();
    }
    
    // Example 7: Method References
    private static void example7_MethodReferences() {
        System.out.println("Example 7: Method References");
        System.out.println("----------------------------");
        
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        
        // Static method reference
        names.forEach(System.out::println);
        
        // Instance method reference
        List<String> upperNames = names.stream()
            .map(String::toUpperCase)
            .collect(java.util.stream.Collectors.toList());
        
        System.out.println("Uppercase names: " + upperNames);
        System.out.println();
    }
}

