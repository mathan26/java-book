package com.example.corejava.innerclass;

/**
 * Inner Classes Examples
 * 
 * Demonstrates different types of inner classes:
 * - Member Inner Class
 * - Static Nested Class
 * - Local Inner Class
 * - Anonymous Inner Class
 * - Lambda expressions
 */
public class InnerClassExamples {
    
    private String outerField = "Outer field";
    private static String staticOuterField = "Static outer field";
    
    public static void main(String[] args) {
        System.out.println("=== Inner Classes Examples ===\n");
        
        // Example 1: Member Inner Class
        example1_MemberInnerClass();
        
        // Example 2: Static Nested Class
        example2_StaticNestedClass();
        
        // Example 3: Local Inner Class
        example3_LocalInnerClass();
        
        // Example 4: Anonymous Inner Class
        example4_AnonymousInnerClass();
        
        // Example 5: Lambda expressions
        example5_LambdaExpressions();
        
        // Example 6: Accessing outer class members
        example6_AccessingOuterMembers();
    }
    
    /**
     * Example 1: Member Inner Class
     */
    private static void example1_MemberInnerClass() {
        System.out.println("Example 1: Member Inner Class");
        System.out.println("-----------------------------");
        
        OuterClass outer = new OuterClass();
        OuterClass.InnerClass inner = outer.new InnerClass();
        inner.display();
        
        System.out.println();
    }
    
    /**
     * Example 2: Static Nested Class
     */
    private static void example2_StaticNestedClass() {
        System.out.println("Example 2: Static Nested Class");
        System.out.println("------------------------------");
        
        OuterClass.StaticNestedClass staticNested = new OuterClass.StaticNestedClass();
        staticNested.display();
        
        System.out.println();
    }
    
    /**
     * Example 3: Local Inner Class
     */
    private static void example3_LocalInnerClass() {
        System.out.println("Example 3: Local Inner Class");
        System.out.println("---------------------------");
        
        class LocalClass {
            void display() {
                System.out.println("Local inner class method");
            }
        }
        
        LocalClass local = new LocalClass();
        local.display();
        
        System.out.println();
    }
    
    /**
     * Example 4: Anonymous Inner Class
     */
    private static void example4_AnonymousInnerClass() {
        System.out.println("Example 4: Anonymous Inner Class");
        System.out.println("--------------------------------");
        
        // Anonymous class implementing interface
        Greeting greeting = new Greeting() {
            @Override
            public void greet() {
                System.out.println("Hello from anonymous class");
            }
        };
        greeting.greet();
        
        // Anonymous class extending class
        Animal animal = new Animal() {
            @Override
            public void makeSound() {
                System.out.println("Anonymous animal sound");
            }
        };
        animal.makeSound();
        
        System.out.println();
    }
    
    /**
     * Example 5: Lambda expressions
     */
    private static void example5_LambdaExpressions() {
        System.out.println("Example 5: Lambda Expressions");
        System.out.println("-----------------------------");
        
        // Lambda implementing functional interface
        Greeting greeting = () -> System.out.println("Hello from lambda");
        greeting.greet();
        
        // Lambda with parameters
        Calculator add = (a, b) -> a + b;
        Calculator multiply = (a, b) -> a * b;
        
        System.out.println("Add: " + add.calculate(5, 3));
        System.out.println("Multiply: " + multiply.calculate(5, 3));
        
        System.out.println();
    }
    
    /**
     * Example 6: Accessing outer class members
     */
    private static void example6_AccessingOuterMembers() {
        System.out.println("Example 6: Accessing Outer Class Members");
        System.out.println("----------------------------------------");
        
        InnerClassExamples outer = new InnerClassExamples();
        outer.accessOuterMembers();
        
        System.out.println();
    }
    
    public void accessOuterMembers() {
        class LocalInner {
            void display() {
                System.out.println("Accessing outer field: " + outerField);
                System.out.println("Accessing static outer field: " + staticOuterField);
            }
        }
        
        LocalInner local = new LocalInner();
        local.display();
    }
    
    // ==================== Supporting Classes ====================
    
    /**
     * Outer class with inner classes
     */
    static class OuterClass {
        private String outerField = "Outer field";
        private static String staticOuterField = "Static outer field";
        
        /**
         * Member Inner Class
         */
        class InnerClass {
            void display() {
                System.out.println("Member inner class");
                System.out.println("Can access outer field: " + outerField);
                System.out.println("Can access static outer field: " + staticOuterField);
            }
        }
        
        /**
         * Static Nested Class
         */
        static class StaticNestedClass {
            void display() {
                System.out.println("Static nested class");
                // Cannot access non-static outer field
                System.out.println("Can access static outer field: " + staticOuterField);
            }
        }
    }
    
    /**
     * Functional interface for lambda
     */
    @FunctionalInterface
    interface Greeting {
        void greet();
    }
    
    /**
     * Abstract class
     */
    abstract static class Animal {
        abstract void makeSound();
    }
    
    /**
     * Functional interface for calculator
     */
    @FunctionalInterface
    interface Calculator {
        int calculate(int a, int b);
    }
}

