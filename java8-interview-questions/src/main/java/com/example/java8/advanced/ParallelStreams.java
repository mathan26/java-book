package com.example.java8.advanced;

import com.example.java8.model.Employee;
import com.example.java8.util.EmployeeData;

import java.util.List;
import java.util.stream.IntStream;

/**
 * Parallel Streams Examples
 * 
 * Parallel streams allow operations to be executed in parallel
 * Useful for CPU-intensive operations on large datasets
 */
public class ParallelStreams {
    
    public static void main(String[] args) {
        System.out.println("=== Parallel Streams Examples ===\n");
        
        List<Employee> employees = EmployeeData.getEmployees();
        
        // Example 1: Sequential vs Parallel
        example1_SequentialVsParallel();
        
        // Example 2: Parallel Stream Operations
        example2_ParallelOperations(employees);
        
        // Example 3: Performance Comparison
        example3_PerformanceComparison();
        
        // Example 4: When to use Parallel Streams
        example4_WhenToUseParallel();
    }
    
    // Example 1: Sequential vs Parallel
    private static void example1_SequentialVsParallel() {
        System.out.println("Example 1: Sequential vs Parallel");
        System.out.println("-----------------------------------");
        
        List<Integer> numbers = IntStream.rangeClosed(1, 10)
            .boxed()
            .collect(java.util.stream.Collectors.toList());
        
        System.out.println("Sequential stream:");
        numbers.stream()
            .forEach(num -> System.out.println(
                Thread.currentThread().getName() + ": " + num));
        
        System.out.println("\nParallel stream:");
        numbers.parallelStream()
            .forEach(num -> System.out.println(
                Thread.currentThread().getName() + ": " + num));
        System.out.println();
    }
    
    // Example 2: Parallel Stream Operations
    private static void example2_ParallelOperations(List<Employee> employees) {
        System.out.println("Example 2: Parallel Stream Operations");
        System.out.println("--------------------------------------");
        
        // Parallel filter and collect
        List<Employee> itEmployees = employees.parallelStream()
            .filter(emp -> "IT".equals(emp.getDepartment()))
            .collect(java.util.stream.Collectors.toList());
        
        System.out.println("IT Employees (parallel): " + itEmployees.size());
        
        // Parallel sum
        double totalSalary = employees.parallelStream()
            .mapToDouble(Employee::getSalary)
            .sum();
        
        System.out.println("Total Salary (parallel): $" + totalSalary);
        System.out.println();
    }
    
    // Example 3: Performance Comparison
    private static void example3_PerformanceComparison() {
        System.out.println("Example 3: Performance Comparison");
        System.out.println("---------------------------------");
        
        int size = 1000000;
        List<Integer> numbers = IntStream.rangeClosed(1, size)
            .boxed()
            .collect(java.util.stream.Collectors.toList());
        
        // Sequential
        long start = System.currentTimeMillis();
        long sequentialSum = numbers.stream()
            .mapToLong(Integer::longValue)
            .sum();
        long sequentialTime = System.currentTimeMillis() - start;
        
        // Parallel
        start = System.currentTimeMillis();
        long parallelSum = numbers.parallelStream()
            .mapToLong(Integer::longValue)
            .sum();
        long parallelTime = System.currentTimeMillis() - start;
        
        System.out.println("Sequential sum: " + sequentialSum + " (Time: " + sequentialTime + "ms)");
        System.out.println("Parallel sum: " + parallelSum + " (Time: " + parallelTime + "ms)");
        System.out.println("Speedup: " + (sequentialTime > 0 ? 
            String.format("%.2f", (double)sequentialTime / parallelTime) + "x" : "N/A"));
        System.out.println();
    }
    
    // Example 4: When to use Parallel Streams
    private static void example4_WhenToUseParallel() {
        System.out.println("Example 4: When to use Parallel Streams");
        System.out.println("---------------------------------------");
        
        System.out.println("Use parallel streams when:");
        System.out.println("  - Large datasets (10000+ elements)");
        System.out.println("  - CPU-intensive operations");
        System.out.println("  - Independent operations");
        System.out.println("  - No shared state between operations");
        System.out.println();
        System.out.println("Avoid parallel streams when:");
        System.out.println("  - Small datasets");
        System.out.println("  - I/O operations");
        System.out.println("  - Operations depend on shared state");
        System.out.println("  - Order matters");
        System.out.println();
    }
}

