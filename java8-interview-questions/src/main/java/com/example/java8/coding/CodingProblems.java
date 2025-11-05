package com.example.java8.coding;

import com.example.java8.model.Employee;
import com.example.java8.util.EmployeeData;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Coding Problems - Common Interview Questions
 * 
 * Real-world coding problems solved using Java 8 features
 */
public class CodingProblems {
    
    public static void main(String[] args) {
        System.out.println("=== Coding Problems - Interview Questions ===\n");
        
        List<Employee> employees = EmployeeData.getEmployees();
        
        // Problem 1: Find highest paid employee
        problem1_HighestPaidEmployee(employees);
        
        // Problem 2: Group employees by department
        problem2_GroupByDepartment(employees);
        
        // Problem 3: Get employees with salary > 60000
        problem3_HighSalaryEmployees(employees);
        
        // Problem 4: Calculate average salary by department
        problem4_AverageSalaryByDepartment(employees);
        
        // Problem 5: Find duplicate numbers
        problem5_FindDuplicates();
        
        // Problem 6: Check if string is palindrome
        problem6_CheckPalindrome();
        
        // Problem 7: Find second highest number
        problem7_SecondHighest();
        
        // Problem 8: Count words in string
        problem8_CountWords();
        
        // Problem 9: Find longest string
        problem9_LongestString();
        
        // Problem 10: Sum of even numbers
        problem10_SumOfEvenNumbers();
    }
    
    // Problem 1: Find highest paid employee
    private static void problem1_HighestPaidEmployee(List<Employee> employees) {
        System.out.println("Problem 1: Find highest paid employee");
        System.out.println("-------------------------------------");
        
        Optional<Employee> highestPaid = employees.stream()
            .max(Comparator.comparing(Employee::getSalary));
        
        highestPaid.ifPresent(emp -> 
            System.out.println("Highest paid employee: " + emp.getName() + 
                " - $" + emp.getSalary()));
        System.out.println();
    }
    
    // Problem 2: Group employees by department
    private static void problem2_GroupByDepartment(List<Employee> employees) {
        System.out.println("Problem 2: Group employees by department");
        System.out.println("----------------------------------------");
        
        Map<String, List<Employee>> byDepartment = employees.stream()
            .collect(Collectors.groupingBy(Employee::getDepartment));
        
        byDepartment.forEach((dept, empList) -> {
            System.out.println(dept + " (" + empList.size() + " employees):");
            empList.forEach(emp -> System.out.println("  - " + emp.getName()));
        });
        System.out.println();
    }
    
    // Problem 3: Get employees with salary > 60000
    private static void problem3_HighSalaryEmployees(List<Employee> employees) {
        System.out.println("Problem 3: Get employees with salary > 60000");
        System.out.println("--------------------------------------------");
        
        List<Employee> highSalary = employees.stream()
            .filter(emp -> emp.getSalary() > 60000)
            .sorted(Comparator.comparing(Employee::getSalary).reversed())
            .collect(Collectors.toList());
        
        System.out.println("High salary employees:");
        highSalary.forEach(emp -> 
            System.out.println("  - " + emp.getName() + ": $" + emp.getSalary()));
        System.out.println();
    }
    
    // Problem 4: Calculate average salary by department
    private static void problem4_AverageSalaryByDepartment(List<Employee> employees) {
        System.out.println("Problem 4: Calculate average salary by department");
        System.out.println("------------------------------------------------");
        
        Map<String, Double> avgSalaryByDept = employees.stream()
            .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.averagingDouble(Employee::getSalary)
            ));
        
        avgSalaryByDept.forEach((dept, avgSalary) -> 
            System.out.println(dept + " department average salary: $" + 
                String.format("%.2f", avgSalary)));
        System.out.println();
    }
    
    // Problem 5: Find duplicate numbers
    private static void problem5_FindDuplicates() {
        System.out.println("Problem 5: Find duplicate numbers");
        System.out.println("----------------------------------");
        
        List<Integer> numbers = Arrays.asList(1, 2, 3, 2, 4, 5, 3, 6, 7, 3);
        
        Set<Integer> duplicates = numbers.stream()
            .filter(n -> Collections.frequency(numbers, n) > 1)
            .collect(Collectors.toSet());
        
        System.out.println("Numbers: " + numbers);
        System.out.println("Duplicates: " + duplicates);
        System.out.println();
    }
    
    // Problem 6: Check if string is palindrome
    private static void problem6_CheckPalindrome() {
        System.out.println("Problem 6: Check if string is palindrome");
        System.out.println("---------------------------------------");
        
        String[] words = {"racecar", "hello", "level", "java"};
        
        for (String word : words) {
            boolean isPalindrome = IntStream.range(0, word.length() / 2)
                .allMatch(i -> word.charAt(i) == word.charAt(word.length() - 1 - i));
            
            System.out.println(word + " is " + (isPalindrome ? "a palindrome" : "not a palindrome"));
        }
        System.out.println();
    }
    
    // Problem 7: Find second highest number
    private static void problem7_SecondHighest() {
        System.out.println("Problem 7: Find second highest number");
        System.out.println("--------------------------------------");
        
        List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);
        
        Optional<Integer> secondHighest = numbers.stream()
            .sorted(Comparator.reverseOrder())
            .skip(1)
            .findFirst();
        
        secondHighest.ifPresent(n -> 
            System.out.println("Second highest number: " + n));
        System.out.println();
    }
    
    // Problem 8: Count words in string
    private static void problem8_CountWords() {
        System.out.println("Problem 8: Count words in string");
        System.out.println("---------------------------------");
        
        String text = "Java 8 is a powerful programming language";
        
        long wordCount = Arrays.stream(text.split("\\s+"))
            .count();
        
        System.out.println("Text: " + text);
        System.out.println("Word count: " + wordCount);
        System.out.println();
    }
    
    // Problem 9: Find longest string
    private static void problem9_LongestString() {
        System.out.println("Problem 9: Find longest string");
        System.out.println("------------------------------");
        
        List<String> strings = Arrays.asList("Java", "Python", "JavaScript", "C++", "Go");
        
        Optional<String> longest = strings.stream()
            .max(Comparator.comparing(String::length));
        
        longest.ifPresent(s -> 
            System.out.println("Longest string: " + s + " (length: " + s.length() + ")"));
        System.out.println();
    }
    
    // Problem 10: Sum of even numbers
    private static void problem10_SumOfEvenNumbers() {
        System.out.println("Problem 10: Sum of even numbers");
        System.out.println("-------------------------------");
        
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        
        int sum = numbers.stream()
            .filter(n -> n % 2 == 0)
            .mapToInt(Integer::intValue)
            .sum();
        
        System.out.println("Numbers: " + numbers);
        System.out.println("Sum of even numbers: " + sum);
        System.out.println();
    }
}

