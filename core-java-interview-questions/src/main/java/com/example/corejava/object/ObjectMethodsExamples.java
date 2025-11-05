package com.example.corejava.object;

import java.util.Objects;

/**
 * Object Class Methods Examples
 * 
 * Demonstrates Object class methods:
 * - equals() and hashCode()
 * - toString()
 * - clone()
 * - finalize()
 * - getClass()
 * - wait(), notify(), notifyAll()
 */
public class ObjectMethodsExamples {
    
    public static void main(String[] args) {
        System.out.println("=== Object Class Methods Examples ===\n");
        
        // Example 1: equals() and hashCode()
        example1_EqualsAndHashCode();
        
        // Example 2: toString()
        example2_ToString();
        
        // Example 3: clone()
        example3_Clone();
        
        // Example 4: getClass()
        example4_GetClass();
        
        // Example 5: equals() and hashCode() contract
        example5_EqualsHashCodeContract();
        
        // Example 6: Custom equals() and hashCode()
        example6_CustomEqualsHashCode();
    }
    
    /**
     * Example 1: equals() and hashCode()
     */
    private static void example1_EqualsAndHashCode() {
        System.out.println("Example 1: equals() and hashCode()");
        System.out.println("----------------------------------");
        
        Person person1 = new Person("John", 25);
        Person person2 = new Person("John", 25);
        Person person3 = new Person("Jane", 30);
        
        // Default equals() uses == (reference equality)
        System.out.println("person1 == person2: " + (person1 == person2));
        System.out.println("person1.equals(person2): " + person1.equals(person2));
        
        System.out.println("person1.hashCode(): " + person1.hashCode());
        System.out.println("person2.hashCode(): " + person2.hashCode());
        System.out.println("person3.hashCode(): " + person3.hashCode());
        
        System.out.println();
    }
    
    /**
     * Example 2: toString()
     */
    private static void example2_ToString() {
        System.out.println("Example 2: toString()");
        System.out.println("--------------------");
        
        Person person = new Person("John", 25);
        System.out.println("Default toString(): " + person.toString());
        System.out.println("Implicit toString(): " + person);
        
        Employee emp = new Employee("Jane", 30, "Engineer");
        System.out.println("Custom toString(): " + emp);
        
        System.out.println();
    }
    
    /**
     * Example 3: clone()
     */
    private static void example3_Clone() {
        System.out.println("Example 3: clone()");
        System.out.println("-----------------");
        
        try {
            CloneablePerson original = new CloneablePerson("John", 25);
            CloneablePerson cloned = (CloneablePerson) original.clone();
            
            System.out.println("Original: " + original);
            System.out.println("Cloned: " + cloned);
            System.out.println("Are equal? " + original.equals(cloned));
            System.out.println("Same reference? " + (original == cloned));
            
            // Modify original
            original.setAge(30);
            System.out.println("After modifying original:");
            System.out.println("Original: " + original);
            System.out.println("Cloned: " + cloned);
            
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
        }
        
        System.out.println();
    }
    
    /**
     * Example 4: getClass()
     */
    private static void example4_GetClass() {
        System.out.println("Example 4: getClass()");
        System.out.println("--------------------");
        
        Person person = new Person("John", 25);
        Employee emp = new Employee("Jane", 30, "Engineer");
        
        System.out.println("person.getClass(): " + person.getClass());
        System.out.println("person.getClass().getName(): " + person.getClass().getName());
        System.out.println("person.getClass().getSimpleName(): " + person.getClass().getSimpleName());
        
        System.out.println("emp.getClass(): " + emp.getClass());
        System.out.println("emp instanceof Person: " + (emp instanceof Person));
        System.out.println("emp instanceof Employee: " + (emp instanceof Employee));
        
        System.out.println();
    }
    
    /**
     * Example 5: equals() and hashCode() contract
     */
    private static void example5_EqualsHashCodeContract() {
        System.out.println("Example 5: equals() and hashCode() Contract");
        System.out.println("-------------------------------------------");
        
        System.out.println("Contract rules:");
        System.out.println("1. If two objects are equal, they must have the same hashCode");
        System.out.println("2. If two objects have the same hashCode, they may not be equal");
        System.out.println("3. hashCode() should be consistent (same value for same object)");
        
        Student s1 = new Student("John", 25);
        Student s2 = new Student("John", 25);
        Student s3 = new Student("Jane", 30);
        
        System.out.println("\ns1.equals(s2): " + s1.equals(s2));
        System.out.println("s1.hashCode() == s2.hashCode(): " + (s1.hashCode() == s2.hashCode()));
        
        System.out.println("\ns1.equals(s3): " + s1.equals(s3));
        System.out.println("s1.hashCode() == s3.hashCode(): " + (s1.hashCode() == s3.hashCode()));
        
        System.out.println();
    }
    
    /**
     * Example 6: Custom equals() and hashCode()
     */
    private static void example6_CustomEqualsHashCode() {
        System.out.println("Example 6: Custom equals() and hashCode()");
        System.out.println("----------------------------------------");
        
        Product p1 = new Product("Laptop", 1000.0);
        Product p2 = new Product("Laptop", 1000.0);
        Product p3 = new Product("Mouse", 20.0);
        
        System.out.println("p1.equals(p2): " + p1.equals(p2));
        System.out.println("p1.hashCode() == p2.hashCode(): " + (p1.hashCode() == p2.hashCode()));
        System.out.println("p1.equals(p3): " + p1.equals(p3));
        
        // Using in HashSet
        java.util.Set<Product> products = new java.util.HashSet<>();
        products.add(p1);
        products.add(p2);
        products.add(p3);
        
        System.out.println("HashSet size (p1 and p2 are equal): " + products.size());
        
        System.out.println();
    }
    
    // ==================== Supporting Classes ====================
    
    /**
     * Person class without equals() and hashCode() override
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
        public void setAge(int age) { this.age = age; }
    }
    
    /**
     * Employee class with custom toString()
     */
    static class Employee extends Person {
        private String department;
        
        public Employee(String name, int age, String department) {
            super(name, age);
            this.department = department;
        }
        
        @Override
        public String toString() {
            return "Employee{name='" + getName() + "', age=" + getAge() + 
                   ", department='" + department + "'}";
        }
    }
    
    /**
     * CloneablePerson class implementing Cloneable
     */
    static class CloneablePerson implements Cloneable {
        private String name;
        private int age;
        
        public CloneablePerson(String name, int age) {
            this.name = name;
            this.age = age;
        }
        
        public void setAge(int age) { this.age = age; }
        
        @Override
        public Object clone() throws CloneNotSupportedException {
            return super.clone(); // Shallow clone
        }
        
        @Override
        public String toString() {
            return "CloneablePerson{name='" + name + "', age=" + age + "}";
        }
    }
    
    /**
     * Student class with proper equals() and hashCode()
     */
    static class Student {
        private String name;
        private int age;
        
        public Student(String name, int age) {
            this.name = name;
            this.age = age;
        }
        
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Student student = (Student) obj;
            return age == student.age && Objects.equals(name, student.name);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(name, age);
        }
        
        @Override
        public String toString() {
            return "Student{name='" + name + "', age=" + age + "}";
        }
    }
    
    /**
     * Product class with custom equals() and hashCode()
     */
    static class Product {
        private String name;
        private double price;
        
        public Product(String name, double price) {
            this.name = name;
            this.price = price;
        }
        
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Product product = (Product) obj;
            return Double.compare(product.price, price) == 0 &&
                   Objects.equals(name, product.name);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(name, price);
        }
        
        @Override
        public String toString() {
            return "Product{name='" + name + "', price=" + price + "}";
        }
    }
}

