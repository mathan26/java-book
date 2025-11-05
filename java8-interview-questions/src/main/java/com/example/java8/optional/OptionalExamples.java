package com.example.java8.optional;

import com.example.java8.model.Employee;
import com.example.java8.util.EmployeeData;

import java.util.List;
import java.util.Optional;

/**
 * Optional Examples
 * 
 * Optional is a container object that may or may not contain a value
 * Helps avoid NullPointerException
 */
public class OptionalExamples {
    
    public static void main(String[] args) {
        System.out.println("=== Optional Examples ===\n");
        
        List<Employee> employees = EmployeeData.getEmployees();
        
        // Example 1: Creating Optional
        example1_CreatingOptional();
        
        // Example 2: Checking if value exists
        example2_CheckingValue();
        
        // Example 3: Getting value safely
        example3_GettingValue();
        
        // Example 4: Default values
        example4_DefaultValues();
        
        // Example 5: Filter and Map
        example5_FilterAndMap();
        
        // Example 6: Chaining Operations
        example6_ChainingOperations();
        
        // Example 7: Real-world example
        example7_RealWorldExample(employees);
    }
    
    // Example 1: Creating Optional
    private static void example1_CreatingOptional() {
        System.out.println("Example 1: Creating Optional");
        System.out.println("---------------------------");
        
        // Empty Optional
        Optional<String> empty = Optional.empty();
        System.out.println("Empty Optional: " + empty);
        
        // Optional with value
        Optional<String> withValue = Optional.of("Hello");
        System.out.println("Optional with value: " + withValue);
        
        // Optional.ofNullable - can be null
        String nullable = null;
        Optional<String> nullableOpt = Optional.ofNullable(nullable);
        System.out.println("Optional.ofNullable(null): " + nullableOpt);
        System.out.println();
    }
    
    // Example 2: Checking if value exists
    private static void example2_CheckingValue() {
        System.out.println("Example 2: Checking if value exists");
        System.out.println("-----------------------------------");
        
        Optional<String> present = Optional.of("Hello");
        Optional<String> absent = Optional.empty();
        
        System.out.println("Present Optional isPresent: " + present.isPresent());
        System.out.println("Absent Optional isPresent: " + absent.isPresent());
        System.out.println();
    }
    
    // Example 3: Getting value safely
    private static void example3_GettingValue() {
        System.out.println("Example 3: Getting value safely");
        System.out.println("--------------------------------");
        
        Optional<String> optional = Optional.of("Hello World");
        
        // Using get() - throws exception if empty
        if (optional.isPresent()) {
            System.out.println("Value: " + optional.get());
        }
        
        // Using ifPresent - safer
        optional.ifPresent(value -> System.out.println("Value exists: " + value));
        
        // Using orElse
        String value = optional.orElse("Default");
        System.out.println("Value or default: " + value);
        System.out.println();
    }
    
    // Example 4: Default values
    private static void example4_DefaultValues() {
        System.out.println("Example 4: Default values");
        System.out.println("-------------------------");
        
        Optional<String> empty = Optional.empty();
        
        // orElse - returns default if empty
        String value1 = empty.orElse("Default Value");
        System.out.println("orElse: " + value1);
        
        // orElseGet - lazy evaluation
        String value2 = empty.orElseGet(() -> "Lazy Default Value");
        System.out.println("orElseGet: " + value2);
        
        // orElseThrow - throw exception if empty
        try {
            String value3 = empty.orElseThrow(() -> new RuntimeException("No value found"));
        } catch (RuntimeException e) {
            System.out.println("orElseThrow: " + e.getMessage());
        }
        System.out.println();
    }
    
    // Example 5: Filter and Map
    private static void example5_FilterAndMap() {
        System.out.println("Example 5: Filter and Map");
        System.out.println("--------------------------");
        
        Optional<String> optional = Optional.of("Hello");
        
        // Filter
        Optional<String> filtered = optional.filter(s -> s.length() > 3);
        System.out.println("Filtered (>3 chars): " + filtered);
        
        // Map
        Optional<Integer> length = optional.map(String::length);
        System.out.println("Mapped to length: " + length);
        
        // FlatMap
        Optional<String> flatMapped = optional.flatMap(s -> Optional.of(s.toUpperCase()));
        System.out.println("FlatMapped to uppercase: " + flatMapped);
        System.out.println();
    }
    
    // Example 6: Chaining Operations
    private static void example6_ChainingOperations() {
        System.out.println("Example 6: Chaining Operations");
        System.out.println("------------------------------");
        
        Optional<String> optional = Optional.of("  Hello World  ");
        
        String result = optional
            .map(String::trim)
            .map(String::toUpperCase)
            .filter(s -> s.length() > 5)
            .orElse("Default");
        
        System.out.println("Chained result: " + result);
        System.out.println();
    }
    
    // Example 7: Real-world example
    private static void example7_RealWorldExample(List<Employee> employees) {
        System.out.println("Example 7: Real-world example");
        System.out.println("------------------------------");
        
        // Find employee by ID and get name safely
        Long employeeId = 5L;
        
        Optional<Employee> employee = employees.stream()
            .filter(emp -> emp.getId().equals(employeeId))
            .findFirst();
        
        String name = employee
            .map(Employee::getName)
            .orElse("Employee not found");
        
        System.out.println("Employee ID " + employeeId + ": " + name);
        
        // Get salary or default
        Double salary = employee
            .map(Employee::getSalary)
            .orElse(0.0);
        
        System.out.println("Salary: $" + salary);
        System.out.println();
    }
}

