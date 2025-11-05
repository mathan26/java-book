package com.example.corejava.generics;

import java.util.ArrayList;
import java.util.List;

/**
 * Generics Examples
 * 
 * Demonstrates Java Generics:
 * - Generic classes
 * - Generic methods
 * - Wildcards (? extends, ? super)
 * - Type erasure
 * - Bounded type parameters
 * - Generic interfaces
 */
public class GenericsExamples {
    
    public static void main(String[] args) {
        System.out.println("=== Generics Examples ===\n");
        
        // Example 1: Generic class
        example1_GenericClass();
        
        // Example 2: Generic method
        example2_GenericMethod();
        
        // Example 3: Wildcards - Upper bound (? extends)
        example3_UpperBoundWildcard();
        
        // Example 4: Wildcards - Lower bound (? super)
        example4_LowerBoundWildcard();
        
        // Example 5: Bounded type parameters
        example5_BoundedTypeParameters();
        
        // Example 6: Generic interface
        example6_GenericInterface();
        
        // Example 7: Type erasure
        example7_TypeErasure();
    }
    
    /**
     * Example 1: Generic class
     */
    private static void example1_GenericClass() {
        System.out.println("Example 1: Generic Class");
        System.out.println("----------------------");
        
        Box<String> stringBox = new Box<>();
        stringBox.setItem("Hello");
        System.out.println("String box: " + stringBox.getItem());
        
        Box<Integer> integerBox = new Box<>();
        integerBox.setItem(42);
        System.out.println("Integer box: " + integerBox.getItem());
        
        Box<Double> doubleBox = new Box<>();
        doubleBox.setItem(3.14);
        System.out.println("Double box: " + doubleBox.getItem());
        
        System.out.println();
    }
    
    /**
     * Example 2: Generic method
     */
    private static void example2_GenericMethod() {
        System.out.println("Example 2: Generic Method");
        System.out.println("-----------------------");
        
        System.out.println("Max of 5, 10: " + findMax(5, 10));
        System.out.println("Max of 3.5, 2.8: " + findMax(3.5, 2.8));
        System.out.println("Max of 'apple', 'banana': " + findMax("apple", "banana"));
        
        Integer[] intArray = {1, 2, 3, 4, 5};
        System.out.println("Array: " + arrayToString(intArray));
        
        String[] strArray = {"A", "B", "C"};
        System.out.println("Array: " + arrayToString(strArray));
        
        System.out.println();
    }
    
    /**
     * Example 3: Upper bound wildcard (? extends)
     */
    private static void example3_UpperBoundWildcard() {
        System.out.println("Example 3: Upper Bound Wildcard (? extends)");
        System.out.println("-------------------------------------------");
        
        List<Integer> integers = new ArrayList<>();
        integers.add(1);
        integers.add(2);
        integers.add(3);
        
        List<Double> doubles = new ArrayList<>();
        doubles.add(1.1);
        doubles.add(2.2);
        doubles.add(3.3);
        
        System.out.println("Sum of integers: " + sumNumbers(integers));
        System.out.println("Sum of doubles: " + sumNumbers(doubles));
        
        System.out.println();
    }
    
    /**
     * Example 4: Lower bound wildcard (? super)
     */
    private static void example4_LowerBoundWildcard() {
        System.out.println("Example 4: Lower Bound Wildcard (? super)");
        System.out.println("----------------------------------------");
        
        List<Number> numbers = new ArrayList<>();
        addNumbers(numbers, 1);
        addNumbers(numbers, 2.5);
        addNumbers(numbers, 3);
        
        System.out.println("Numbers list: " + numbers);
        
        List<Object> objects = new ArrayList<>();
        addNumbers(objects, 10);
        addNumbers(objects, 20.5);
        System.out.println("Objects list: " + objects);
        
        System.out.println();
    }
    
    /**
     * Example 5: Bounded type parameters
     */
    private static void example5_BoundedTypeParameters() {
        System.out.println("Example 5: Bounded Type Parameters");
        System.out.println("---------------------------------");
        
        Calculator<Integer> intCalc = new Calculator<>();
        System.out.println("Integer sum: " + intCalc.add(10, 20));
        
        Calculator<Double> doubleCalc = new Calculator<>();
        System.out.println("Double sum: " + doubleCalc.add(10.5, 20.5));
        
        // Calculator<String> strCalc = new Calculator<>(); // Compilation error!
        
        System.out.println();
    }
    
    /**
     * Example 6: Generic interface
     */
    private static void example6_GenericInterface() {
        System.out.println("Example 6: Generic Interface");
        System.out.println("---------------------------");
        
        Repository<String> stringRepo = new StringRepository();
        stringRepo.save("Hello");
        System.out.println("Retrieved: " + stringRepo.findById(1));
        
        Repository<Integer> intRepo = new IntegerRepository();
        intRepo.save(42);
        System.out.println("Retrieved: " + intRepo.findById(1));
        
        System.out.println();
    }
    
    /**
     * Example 7: Type erasure
     */
    private static void example7_TypeErasure() {
        System.out.println("Example 7: Type Erasure");
        System.out.println("---------------------");
        
        // At runtime, generic types are erased
        List<String> stringList = new ArrayList<>();
        List<Integer> integerList = new ArrayList<>();
        
        // Both have the same class at runtime
        System.out.println("String list class: " + stringList.getClass());
        System.out.println("Integer list class: " + integerList.getClass());
        System.out.println("Are classes equal? " + (stringList.getClass() == integerList.getClass()));
        
        System.out.println();
    }
    
    // ==================== Supporting Classes ====================
    
    /**
     * Generic class
     */
    static class Box<T> {
        private T item;
        
        public void setItem(T item) {
            this.item = item;
        }
        
        public T getItem() {
            return item;
        }
    }
    
    /**
     * Generic method
     */
    public static <T extends Comparable<T>> T findMax(T a, T b) {
        return a.compareTo(b) > 0 ? a : b;
    }
    
    public static <T> String arrayToString(T[] array) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < array.length; i++) {
            sb.append(array[i]);
            if (i < array.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
    
    /**
     * Upper bound wildcard - accepts Number and its subclasses
     */
    public static double sumNumbers(List<? extends Number> numbers) {
        double sum = 0.0;
        for (Number num : numbers) {
            sum += num.doubleValue();
        }
        return sum;
    }
    
    /**
     * Lower bound wildcard - accepts Number and its superclasses
     */
    public static void addNumbers(List<? super Number> list, Number num) {
        list.add(num);
    }
    
    /**
     * Bounded type parameter
     */
    static class Calculator<T extends Number> {
        public double add(T a, T b) {
            return a.doubleValue() + b.doubleValue();
        }
    }
    
    /**
     * Generic interface
     */
    interface Repository<T> {
        void save(T item);
        T findById(int id);
    }
    
    static class StringRepository implements Repository<String> {
        private List<String> storage = new ArrayList<>();
        private int nextId = 1;
        
        @Override
        public void save(String item) {
            storage.add(item);
        }
        
        @Override
        public String findById(int id) {
            return id > 0 && id <= storage.size() ? storage.get(id - 1) : null;
        }
    }
    
    static class IntegerRepository implements Repository<Integer> {
        private List<Integer> storage = new ArrayList<>();
        private int nextId = 1;
        
        @Override
        public void save(Integer item) {
            storage.add(item);
        }
        
        @Override
        public Integer findById(int id) {
            return id > 0 && id <= storage.size() ? storage.get(id - 1) : null;
        }
    }
}

