package com.example.java8.streams;

import com.example.java8.model.Employee;
import com.example.java8.util.EmployeeData;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Streams API Examples
 * 
 * Streams provide a functional approach to process collections
 * Operations: filter, map, reduce, collect, etc.
 */
public class StreamsAPI {
    
    public static void main(String[] args) {
        System.out.println("=== Streams API Examples ===\n");
        
        List<Employee> employees = EmployeeData.getEmployees();
        
        // Example 1: Filter
        example1_Filter(employees);
        
        // Example 2: Map
        example2_Map(employees);
        
        // Example 3: Collect
        example3_Collect(employees);
        
        // Example 4: Reduce
        example4_Reduce(employees);
        
        // Example 5: Sorting
        example5_Sorting(employees);
        
        // Example 6: Grouping
        example6_Grouping(employees);
        
        // Example 7: Partitioning
        example7_Partitioning(employees);
        
        // Example 8: Multiple Operations
        example8_MultipleOperations(employees);
        
        // Example 9: FindFirst, FindAny
        example9_FindOperations(employees);
        
        // Example 10: Statistics
        example10_Statistics(employees);
    }
    
    // Example 1: Filter - Get employees from IT department
    private static void example1_Filter(List<Employee> employees) {
        System.out.println("Example 1: Filter - IT Department Employees");
        System.out.println("--------------------------------------------");
        
        List<Employee> itEmployees = employees.stream()
            .filter(emp -> "IT".equals(emp.getDepartment()))
            .collect(Collectors.toList());
        
        itEmployees.forEach(System.out::println);
        System.out.println();
    }
    
    // Example 2: Map - Get employee names
    private static void example2_Map(List<Employee> employees) {
        System.out.println("Example 2: Map - Employee Names");
        System.out.println("--------------------------------");
        
        List<String> names = employees.stream()
            .map(Employee::getName)
            .collect(Collectors.toList());
        
        System.out.println("Employee names: " + names);
        System.out.println();
    }
    
    // Example 3: Collect - Collect to different collections
    private static void example3_Collect(List<Employee> employees) {
        System.out.println("Example 3: Collect - Different Collections");
        System.out.println("--------------------------------------------");
        
        // Collect to List
        List<String> namesList = employees.stream()
            .map(Employee::getName)
            .collect(Collectors.toList());
        
        // Collect to Set
        Set<String> departmentsSet = employees.stream()
            .map(Employee::getDepartment)
            .collect(Collectors.toSet());
        
        // Collect to Map
        Map<Long, String> idNameMap = employees.stream()
            .collect(Collectors.toMap(Employee::getId, Employee::getName));
        
        System.out.println("Names List: " + namesList);
        System.out.println("Departments Set: " + departmentsSet);
        System.out.println("ID-Name Map: " + idNameMap);
        System.out.println();
    }
    
    // Example 4: Reduce - Calculate total salary
    private static void example4_Reduce(List<Employee> employees) {
        System.out.println("Example 4: Reduce - Total Salary");
        System.out.println("---------------------------------");
        
        Double totalSalary = employees.stream()
            .map(Employee::getSalary)
            .reduce(0.0, Double::sum);
        
        System.out.println("Total Salary: $" + totalSalary);
        System.out.println();
    }
    
    // Example 5: Sorting
    private static void example5_Sorting(List<Employee> employees) {
        System.out.println("Example 5: Sorting");
        System.out.println("-------------------");
        
        // Sort by salary (ascending)
        List<Employee> sortedBySalary = employees.stream()
            .sorted(Comparator.comparing(Employee::getSalary))
            .collect(Collectors.toList());
        
        System.out.println("Sorted by Salary (Ascending):");
        sortedBySalary.forEach(emp -> 
            System.out.println(emp.getName() + " - $" + emp.getSalary()));
        
        System.out.println();
    }
    
    // Example 6: Grouping - Group by department
    private static void example6_Grouping(List<Employee> employees) {
        System.out.println("Example 6: Grouping - By Department");
        System.out.println("------------------------------------");
        
        Map<String, List<Employee>> byDepartment = employees.stream()
            .collect(Collectors.groupingBy(Employee::getDepartment));
        
        byDepartment.forEach((dept, empList) -> {
            System.out.println(dept + " Department:");
            empList.forEach(emp -> System.out.println("  - " + emp.getName()));
        });
        System.out.println();
    }
    
    // Example 7: Partitioning - Partition by salary > 60000
    private static void example7_Partitioning(List<Employee> employees) {
        System.out.println("Example 7: Partitioning - Salary > 60000");
        System.out.println("----------------------------------------");
        
        Map<Boolean, List<Employee>> partitioned = employees.stream()
            .collect(Collectors.partitioningBy(emp -> emp.getSalary() > 60000));
        
        System.out.println("High Salary (>60000):");
        partitioned.get(true).forEach(emp -> 
            System.out.println("  - " + emp.getName() + ": $" + emp.getSalary()));
        
        System.out.println("Low Salary (<=60000):");
        partitioned.get(false).forEach(emp -> 
            System.out.println("  - " + emp.getName() + ": $" + emp.getSalary()));
        System.out.println();
    }
    
    // Example 8: Multiple Operations - Complex query
    private static void example8_MultipleOperations(List<Employee> employees) {
        System.out.println("Example 8: Multiple Operations - Complex Query");
        System.out.println("------------------------------------------------");
        
        // Get average salary of IT employees
        Double avgSalary = employees.stream()
            .filter(emp -> "IT".equals(emp.getDepartment()))
            .mapToDouble(Employee::getSalary)
            .average()
            .orElse(0.0);
        
        System.out.println("Average IT Department Salary: $" + avgSalary);
        System.out.println();
    }
    
    // Example 9: FindFirst, FindAny
    private static void example9_FindOperations(List<Employee> employees) {
        System.out.println("Example 9: FindFirst and FindAny");
        System.out.println("----------------------------------");
        
        Optional<Employee> firstIT = employees.stream()
            .filter(emp -> "IT".equals(emp.getDepartment()))
            .findFirst();
        
        Optional<Employee> anyHR = employees.stream()
            .filter(emp -> "HR".equals(emp.getDepartment()))
            .findAny();
        
        System.out.println("First IT Employee: " + 
            firstIT.map(Employee::getName).orElse("Not found"));
        System.out.println("Any HR Employee: " + 
            anyHR.map(Employee::getName).orElse("Not found"));
        System.out.println();
    }
    
    // Example 10: Statistics
    private static void example10_Statistics(List<Employee> employees) {
        System.out.println("Example 10: Statistics");
        System.out.println("----------------------");
        
        DoubleSummaryStatistics stats = employees.stream()
            .mapToDouble(Employee::getSalary)
            .summaryStatistics();
        
        System.out.println("Salary Statistics:");
        System.out.println("  Count: " + stats.getCount());
        System.out.println("  Sum: $" + stats.getSum());
        System.out.println("  Min: $" + stats.getMin());
        System.out.println("  Max: $" + stats.getMax());
        System.out.println("  Average: $" + stats.getAverage());
        System.out.println();
    }
}

