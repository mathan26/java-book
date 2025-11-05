package com.example.corejava.advanced;

import java.util.HashMap;
import java.util.Map;

/**
 * Advanced Topics Examples
 * 
 * Demonstrates advanced Java topics:
 * - JVM internals
 * - Class loading
 * - Design Patterns (Singleton, Factory, Builder)
 * - SOLID principles
 * - Immutability
 * - Singleton pattern variations
 */
public class AdvancedTopicsExamples {
    
    public static void main(String[] args) {
        System.out.println("=== Advanced Topics Examples ===\n");
        
        // Example 1: Singleton pattern variations
        example1_SingletonPattern();
        
        // Example 2: Factory pattern
        example2_FactoryPattern();
        
        // Example 3: Builder pattern
        example3_BuilderPattern();
        
        // Example 4: Immutable class
        example4_ImmutableClass();
        
        // Example 5: Class loading
        example5_ClassLoading();
        
        // Example 6: SOLID principles
        example6_SOLIDPrinciples();
    }
    
    /**
     * Example 1: Singleton pattern variations
     */
    private static void example1_SingletonPattern() {
        System.out.println("Example 1: Singleton Pattern");
        System.out.println("---------------------------");
        
        // Eager initialization
        SingletonEager eager1 = SingletonEager.getInstance();
        SingletonEager eager2 = SingletonEager.getInstance();
        System.out.println("Eager singleton - Same instance? " + (eager1 == eager2));
        
        // Lazy initialization
        SingletonLazy lazy1 = SingletonLazy.getInstance();
        SingletonLazy lazy2 = SingletonLazy.getInstance();
        System.out.println("Lazy singleton - Same instance? " + (lazy1 == lazy2));
        
        // Thread-safe singleton
        SingletonThreadSafe safe1 = SingletonThreadSafe.getInstance();
        SingletonThreadSafe safe2 = SingletonThreadSafe.getInstance();
        System.out.println("Thread-safe singleton - Same instance? " + (safe1 == safe2));
        
        // Enum singleton (best practice)
        EnumSingleton enum1 = EnumSingleton.INSTANCE;
        EnumSingleton enum2 = EnumSingleton.INSTANCE;
        System.out.println("Enum singleton - Same instance? " + (enum1 == enum2));
        
        System.out.println();
    }
    
    /**
     * Example 2: Factory pattern
     */
    private static void example2_FactoryPattern() {
        System.out.println("Example 2: Factory Pattern");
        System.out.println("------------------------");
        
        Vehicle car = VehicleFactory.createVehicle("car");
        System.out.println("Created: " + car.getType());
        car.start();
        
        Vehicle bike = VehicleFactory.createVehicle("bike");
        System.out.println("Created: " + bike.getType());
        bike.start();
        
        System.out.println();
    }
    
    /**
     * Example 3: Builder pattern
     */
    private static void example3_BuilderPattern() {
        System.out.println("Example 3: Builder Pattern");
        System.out.println("------------------------");
        
        Person person = new Person.Builder()
                .name("John")
                .age(25)
                .email("john@example.com")
                .phone("123-456-7890")
                .build();
        
        System.out.println("Built person: " + person);
        
        System.out.println();
    }
    
    /**
     * Example 4: Immutable class
     */
    private static void example4_ImmutableClass() {
        System.out.println("Example 4: Immutable Class");
        System.out.println("-------------------------");
        
        ImmutablePerson person = new ImmutablePerson("Jane", 30);
        System.out.println("Immutable person: " + person);
        System.out.println("Name: " + person.getName());
        System.out.println("Age: " + person.getAge());
        
        // Cannot modify - immutable
        // person.setName("Bob"); // Compilation error
        
        System.out.println();
    }
    
    /**
     * Example 5: Class loading
     */
    private static void example5_ClassLoading() {
        System.out.println("Example 5: Class Loading");
        System.out.println("------------------------");
        
        Class<?> clazz = String.class;
        
        ClassLoader classLoader = clazz.getClassLoader();
        System.out.println("String class loader: " + classLoader);
        
        System.out.println("\nClass loading hierarchy:");
        System.out.println("1. Bootstrap ClassLoader (rt.jar)");
        System.out.println("2. Extension ClassLoader (extensions)");
        System.out.println("3. Application ClassLoader (classpath)");
        
        System.out.println();
    }
    
    /**
     * Example 6: SOLID principles
     */
    private static void example6_SOLIDPrinciples() {
        System.out.println("Example 6: SOLID Principles");
        System.out.println("--------------------------");
        
        System.out.println("SOLID Principles:");
        System.out.println("S - Single Responsibility Principle");
        System.out.println("O - Open/Closed Principle");
        System.out.println("L - Liskov Substitution Principle");
        System.out.println("I - Interface Segregation Principle");
        System.out.println("D - Dependency Inversion Principle");
        
        System.out.println();
    }
    
    // ==================== Supporting Classes ====================
    
    /**
     * Singleton - Eager initialization
     */
    static class SingletonEager {
        private static final SingletonEager instance = new SingletonEager();
        
        private SingletonEager() {}
        
        public static SingletonEager getInstance() {
            return instance;
        }
    }
    
    /**
     * Singleton - Lazy initialization
     */
    static class SingletonLazy {
        private static SingletonLazy instance;
        
        private SingletonLazy() {}
        
        public static SingletonLazy getInstance() {
            if (instance == null) {
                instance = new SingletonLazy();
            }
            return instance;
        }
    }
    
    /**
     * Singleton - Thread-safe
     */
    static class SingletonThreadSafe {
        private static volatile SingletonThreadSafe instance;
        
        private SingletonThreadSafe() {}
        
        public static SingletonThreadSafe getInstance() {
            if (instance == null) {
                synchronized (SingletonThreadSafe.class) {
                    if (instance == null) {
                        instance = new SingletonThreadSafe();
                    }
                }
            }
            return instance;
        }
    }
    
    /**
     * Singleton - Enum (best practice)
     */
    enum EnumSingleton {
        INSTANCE;
        
        public void doSomething() {
            System.out.println("Doing something");
        }
    }
    
    /**
     * Factory pattern - Vehicle
     */
    interface Vehicle {
        String getType();
        void start();
    }
    
    static class Car implements Vehicle {
        @Override
        public String getType() {
            return "Car";
        }
        
        @Override
        public void start() {
            System.out.println("Car started");
        }
    }
    
    static class Bike implements Vehicle {
        @Override
        public String getType() {
            return "Bike";
        }
        
        @Override
        public void start() {
            System.out.println("Bike started");
        }
    }
    
    /**
     * Vehicle Factory
     */
    static class VehicleFactory {
        public static Vehicle createVehicle(String type) {
            if (type.equalsIgnoreCase("car")) {
                return new Car();
            } else if (type.equalsIgnoreCase("bike")) {
                return new Bike();
            }
            throw new IllegalArgumentException("Unknown vehicle type");
        }
    }
    
    /**
     * Builder pattern - Person
     */
    static class Person {
        private final String name;
        private final int age;
        private final String email;
        private final String phone;
        
        private Person(Builder builder) {
            this.name = builder.name;
            this.age = builder.age;
            this.email = builder.email;
            this.phone = builder.phone;
        }
        
        public static class Builder {
            private String name;
            private int age;
            private String email;
            private String phone;
            
            public Builder name(String name) {
                this.name = name;
                return this;
            }
            
            public Builder age(int age) {
                this.age = age;
                return this;
            }
            
            public Builder email(String email) {
                this.email = email;
                return this;
            }
            
            public Builder phone(String phone) {
                this.phone = phone;
                return this;
            }
            
            public Person build() {
                return new Person(this);
            }
        }
        
        @Override
        public String toString() {
            return "Person{name='" + name + "', age=" + age + 
                   ", email='" + email + "', phone='" + phone + "'}";
        }
    }
    
    /**
     * Immutable class - ImmutablePerson
     */
    static final class ImmutablePerson {
        private final String name;
        private final int age;
        
        public ImmutablePerson(String name, int age) {
            this.name = name;
            this.age = age;
        }
        
        public String getName() {
            return name;
        }
        
        public int getAge() {
            return age;
        }
        
        // No setters - immutable
        
        @Override
        public String toString() {
            return "ImmutablePerson{name='" + name + "', age=" + age + "}";
        }
    }
}

