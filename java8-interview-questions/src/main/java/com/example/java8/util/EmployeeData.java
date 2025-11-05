package com.example.java8.util;

import com.example.java8.model.Employee;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

public class EmployeeData {
    
    public static List<Employee> getEmployees() {
        return Arrays.asList(
            new Employee(1L, "John Doe", 25, "IT", 50000.0, LocalDate.of(2020, 1, 15), "Male"),
            new Employee(2L, "Jane Smith", 30, "HR", 60000.0, LocalDate.of(2019, 3, 20), "Female"),
            new Employee(3L, "Bob Johnson", 35, "IT", 75000.0, LocalDate.of(2018, 6, 10), "Male"),
            new Employee(4L, "Alice Williams", 28, "Finance", 55000.0, LocalDate.of(2020, 9, 5), "Female"),
            new Employee(5L, "Charlie Brown", 32, "IT", 70000.0, LocalDate.of(2019, 11, 12), "Male"),
            new Employee(6L, "Diana Prince", 27, "HR", 58000.0, LocalDate.of(2021, 2, 18), "Female"),
            new Employee(7L, "Edward Norton", 40, "Finance", 80000.0, LocalDate.of(2017, 4, 25), "Male"),
            new Employee(8L, "Fiona Apple", 29, "IT", 65000.0, LocalDate.of(2020, 7, 30), "Female"),
            new Employee(9L, "George Clooney", 45, "Finance", 90000.0, LocalDate.of(2016, 1, 8), "Male"),
            new Employee(10L, "Helen Mirren", 33, "HR", 62000.0, LocalDate.of(2019, 5, 14), "Female")
        );
    }
}

