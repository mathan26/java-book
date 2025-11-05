package com.example.corejava.comparable;

import java.util.*;

/**
 * Comparable and Comparator Examples
 * 
 * Demonstrates:
 * - Comparable interface
 * - Comparator interface
 * - Natural ordering
 * - Custom sorting
 * - Multiple criteria sorting
 * - Lambda expressions with sorting
 */
public class ComparableComparatorExamples {
    
    public static void main(String[] args) {
        System.out.println("=== Comparable and Comparator Examples ===\n");
        
        // Example 1: Comparable interface
        example1_Comparable();
        
        // Example 2: Comparator interface
        example2_Comparator();
        
        // Example 3: Multiple criteria sorting
        example3_MultipleCriteriaSorting();
        
        // Example 4: Lambda expressions with Comparator
        example4_LambdaComparator();
        
        // Example 5: Sorting collections
        example5_SortingCollections();
        
        // Example 6: Custom Comparator
        example6_CustomComparator();
    }
    
    /**
     * Example 1: Comparable interface - Natural ordering
     */
    private static void example1_Comparable() {
        System.out.println("Example 1: Comparable Interface");
        System.out.println("-------------------------------");
        
        List<Student> students = new ArrayList<>();
        students.add(new Student("John", 25, 85));
        students.add(new Student("Jane", 22, 90));
        students.add(new Student("Bob", 28, 75));
        students.add(new Student("Alice", 20, 95));
        
        System.out.println("Before sorting:");
        students.forEach(System.out::println);
        
        Collections.sort(students); // Uses Comparable
        
        System.out.println("\nAfter sorting by age (natural order):");
        students.forEach(System.out::println);
        
        System.out.println();
    }
    
    /**
     * Example 2: Comparator interface - Custom ordering
     */
    private static void example2_Comparator() {
        System.out.println("Example 2: Comparator Interface");
        System.out.println("------------------------------");
        
        List<Person> people = new ArrayList<>();
        people.add(new Person("John", 25));
        people.add(new Person("Jane", 22));
        people.add(new Person("Bob", 28));
        people.add(new Person("Alice", 20));
        
        System.out.println("Before sorting:");
        people.forEach(System.out::println);
        
        // Sort by name using Comparator
        Collections.sort(people, new NameComparator());
        
        System.out.println("\nAfter sorting by name:");
        people.forEach(System.out::println);
        
        // Sort by age using Comparator
        Collections.sort(people, new AgeComparator());
        
        System.out.println("\nAfter sorting by age:");
        people.forEach(System.out::println);
        
        System.out.println();
    }
    
    /**
     * Example 3: Multiple criteria sorting
     */
    private static void example3_MultipleCriteriaSorting() {
        System.out.println("Example 3: Multiple Criteria Sorting");
        System.out.println("-----------------------------------");
        
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("John", "Sales", 5000));
        employees.add(new Employee("Jane", "IT", 6000));
        employees.add(new Employee("Bob", "Sales", 5500));
        employees.add(new Employee("Alice", "IT", 6500));
        
        System.out.println("Before sorting:");
        employees.forEach(System.out::println);
        
        // Sort by department, then by salary
        Collections.sort(employees, new DepartmentSalaryComparator());
        
        System.out.println("\nAfter sorting by department, then salary:");
        employees.forEach(System.out::println);
        
        System.out.println();
    }
    
    /**
     * Example 4: Lambda expressions with Comparator
     */
    private static void example4_LambdaComparator() {
        System.out.println("Example 4: Lambda Expressions with Comparator");
        System.out.println("---------------------------------------------");
        
        List<String> names = new ArrayList<>();
        names.add("John");
        names.add("Jane");
        names.add("Bob");
        names.add("Alice");
        
        System.out.println("Before sorting: " + names);
        
        // Using lambda expression
        names.sort((s1, s2) -> s1.compareTo(s2));
        System.out.println("After sorting (ascending): " + names);
        
        names.sort((s1, s2) -> s2.compareTo(s1));
        System.out.println("After sorting (descending): " + names);
        
        // Using method reference
        names.sort(String::compareTo);
        System.out.println("After sorting (method reference): " + names);
        
        System.out.println();
    }
    
    /**
     * Example 5: Sorting collections
     */
    private static void example5_SortingCollections() {
        System.out.println("Example 5: Sorting Collections");
        System.out.println("-----------------------------");
        
        List<Integer> numbers = new ArrayList<>();
        numbers.add(30);
        numbers.add(10);
        numbers.add(20);
        numbers.add(40);
        
        System.out.println("Before sorting: " + numbers);
        
        // Natural order
        Collections.sort(numbers);
        System.out.println("After sorting (ascending): " + numbers);
        
        // Reverse order
        Collections.sort(numbers, Collections.reverseOrder());
        System.out.println("After sorting (descending): " + numbers);
        
        // Using Comparator.comparing() (Java 8+)
        List<Person> people = new ArrayList<>();
        people.add(new Person("John", 25));
        people.add(new Person("Jane", 22));
        
        people.sort(Comparator.comparing(Person::getName));
        System.out.println("Sorted by name: " + people);
        
        people.sort(Comparator.comparing(Person::getAge));
        System.out.println("Sorted by age: " + people);
        
        System.out.println();
    }
    
    /**
     * Example 6: Custom Comparator
     */
    private static void example6_CustomComparator() {
        System.out.println("Example 6: Custom Comparator");
        System.out.println("--------------------------");
        
        List<Product> products = new ArrayList<>();
        products.add(new Product("Laptop", 1000.0, 5));
        products.add(new Product("Mouse", 20.0, 10));
        products.add(new Product("Keyboard", 50.0, 8));
        
        System.out.println("Before sorting:");
        products.forEach(System.out::println);
        
        // Sort by price
        products.sort(Comparator.comparing(Product::getPrice));
        System.out.println("\nSorted by price:");
        products.forEach(System.out::println);
        
        // Sort by rating (descending)
        products.sort(Comparator.comparing(Product::getRating).reversed());
        System.out.println("\nSorted by rating (descending):");
        products.forEach(System.out::println);
        
        // Sort by price, then by rating
        products.sort(Comparator.comparing(Product::getPrice)
                .thenComparing(Comparator.comparing(Product::getRating).reversed()));
        System.out.println("\nSorted by price, then rating:");
        products.forEach(System.out::println);
        
        System.out.println();
    }
    
    // ==================== Supporting Classes ====================
    
    /**
     * Student class implementing Comparable
     */
    static class Student implements Comparable<Student> {
        private String name;
        private int age;
        private int score;
        
        public Student(String name, int age, int score) {
            this.name = name;
            this.age = age;
            this.score = score;
        }
        
        @Override
        public int compareTo(Student other) {
            // Natural ordering by age
            return Integer.compare(this.age, other.age);
        }
        
        @Override
        public String toString() {
            return "Student{name='" + name + "', age=" + age + ", score=" + score + "}";
        }
    }
    
    /**
     * Person class
     */
    static class Person {
        private String name;
        private int age;
        
        public Person(String name, int age) {
            this.name = name;
            this.age = age;
        }
        
        public String getName() { return name; }
        public int getAge() { return age; }
        
        @Override
        public String toString() {
            return "Person{name='" + name + "', age=" + age + "}";
        }
    }
    
    /**
     * Name Comparator
     */
    static class NameComparator implements Comparator<Person> {
        @Override
        public int compare(Person p1, Person p2) {
            return p1.getName().compareTo(p2.getName());
        }
    }
    
    /**
     * Age Comparator
     */
    static class AgeComparator implements Comparator<Person> {
        @Override
        public int compare(Person p1, Person p2) {
            return Integer.compare(p1.getAge(), p2.getAge());
        }
    }
    
    /**
     * Employee class
     */
    static class Employee {
        private String name;
        private String department;
        private double salary;
        
        public Employee(String name, String department, double salary) {
            this.name = name;
            this.department = department;
            this.salary = salary;
        }
        
        public String getName() { return name; }
        public String getDepartment() { return department; }
        public double getSalary() { return salary; }
        
        @Override
        public String toString() {
            return "Employee{name='" + name + "', department='" + department + 
                   "', salary=" + salary + "}";
        }
    }
    
    /**
     * Department and Salary Comparator
     */
    static class DepartmentSalaryComparator implements Comparator<Employee> {
        @Override
        public int compare(Employee e1, Employee e2) {
            int deptCompare = e1.getDepartment().compareTo(e2.getDepartment());
            if (deptCompare != 0) {
                return deptCompare;
            }
            return Double.compare(e1.getSalary(), e2.getSalary());
        }
    }
    
    /**
     * Product class
     */
    static class Product {
        private String name;
        private double price;
        private int rating;
        
        public Product(String name, double price, int rating) {
            this.name = name;
            this.price = price;
            this.rating = rating;
        }
        
        public String getName() { return name; }
        public double getPrice() { return price; }
        public int getRating() { return rating; }
        
        @Override
        public String toString() {
            return "Product{name='" + name + "', price=" + price + ", rating=" + rating + "}";
        }
    }
}

