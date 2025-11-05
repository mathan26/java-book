package com.example.corejava.annotations;

import java.lang.annotation.*;
import java.lang.reflect.Method;

/**
 * Annotations Examples
 * 
 * Demonstrates Java Annotations:
 * - Built-in annotations
 * - Custom annotations
 * - Annotation retention
 * - Runtime annotations
 * - Meta-annotations
 */
public class AnnotationsExamples {
    
    public static void main(String[] args) {
        System.out.println("=== Annotations Examples ===\n");
        
        // Example 1: Built-in annotations
        example1_BuiltInAnnotations();
        
        // Example 2: Custom annotation
        example2_CustomAnnotation();
        
        // Example 3: Runtime annotation processing
        example3_RuntimeAnnotationProcessing();
        
        // Example 4: Annotation with parameters
        example4_AnnotationWithParameters();
        
        // Example 5: Meta-annotations
        example5_MetaAnnotations();
    }
    
    /**
     * Example 1: Built-in annotations
     */
    private static void example1_BuiltInAnnotations() {
        System.out.println("Example 1: Built-in Annotations");
        System.out.println("------------------------------");
        
        // @Override - Indicates method overriding
        class Parent {
            public void display() {
                System.out.println("Parent display");
            }
        }
        
        class Child extends Parent {
            @Override
            public void display() {
                System.out.println("Child display");
            }
        }
        
        // @Deprecated - Marks as deprecated
        @Deprecated
        class OldClass {
            @Deprecated
            public void oldMethod() {
                System.out.println("This is deprecated");
            }
        }
        
        // @SuppressWarnings - Suppress compiler warnings
        @SuppressWarnings("unused")
        int unusedVariable = 10;
        
        System.out.println("Built-in annotations: @Override, @Deprecated, @SuppressWarnings");
        
        System.out.println();
    }
    
    /**
     * Example 2: Custom annotation
     */
    private static void example2_CustomAnnotation() {
        System.out.println("Example 2: Custom Annotation");
        System.out.println("---------------------------");
        
        @Author(name = "John Doe", date = "2024-01-01")
        class MyClass {
            @Author(name = "Jane Smith", date = "2024-01-02")
            public void myMethod() {
                System.out.println("Method with custom annotation");
            }
        }
        
        System.out.println("Custom annotation applied to class and method");
        
        System.out.println();
    }
    
    /**
     * Example 3: Runtime annotation processing
     */
    private static void example3_RuntimeAnnotationProcessing() {
        System.out.println("Example 3: Runtime Annotation Processing");
        System.out.println("---------------------------------------");
        
        try {
            Class<?> clazz = TestClass.class;
            
            // Check if class has annotation
            if (clazz.isAnnotationPresent(Author.class)) {
                Author author = clazz.getAnnotation(Author.class);
                System.out.println("Class author: " + author.name());
                System.out.println("Date: " + author.date());
            }
            
            // Process method annotations
            Method[] methods = clazz.getMethods();
            for (Method method : methods) {
                if (method.isAnnotationPresent(Author.class)) {
                    Author author = method.getAnnotation(Author.class);
                    System.out.println("Method " + method.getName() + 
                        " - Author: " + author.name());
                }
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        System.out.println();
    }
    
    /**
     * Example 4: Annotation with parameters
     */
    private static void example4_AnnotationWithParameters() {
        System.out.println("Example 4: Annotation with Parameters");
        System.out.println("-----------------------------------");
        
        @Version(major = 1, minor = 0, patch = 0)
        class VersionedClass {
            @Version(major = 2, minor = 1, patch = 5)
            public void versionedMethod() {
                System.out.println("Versioned method");
            }
        }
        
        try {
            Class<?> clazz = VersionedClass.class;
            Version version = clazz.getAnnotation(Version.class);
            if (version != null) {
                System.out.println("Class version: " + version.major() + "." + 
                    version.minor() + "." + version.patch());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        System.out.println();
    }
    
    /**
     * Example 5: Meta-annotations
     */
    private static void example5_MetaAnnotations() {
        System.out.println("Example 5: Meta-annotations");
        System.out.println("---------------------------");
        
        System.out.println("@Retention - Controls annotation retention");
        System.out.println("  - RetentionPolicy.SOURCE - Compile time only");
        System.out.println("  - RetentionPolicy.CLASS - Class file (default)");
        System.out.println("  - RetentionPolicy.RUNTIME - Runtime available");
        
        System.out.println("\n@Target - Specifies where annotation can be used");
        System.out.println("  - ElementType.TYPE - Classes, interfaces");
        System.out.println("  - ElementType.METHOD - Methods");
        System.out.println("  - ElementType.FIELD - Fields");
        System.out.println("  - ElementType.PARAMETER - Parameters");
        
        System.out.println("\n@Documented - Include in Javadoc");
        System.out.println("@Inherited - Inherited by subclasses");
        
        System.out.println();
    }
    
    // ==================== Supporting Classes ====================
    
    /**
     * Custom annotation - Author
     */
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ElementType.TYPE, ElementType.METHOD})
    @interface Author {
        String name();
        String date();
    }
    
    /**
     * Custom annotation - Version
     */
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ElementType.TYPE, ElementType.METHOD})
    @interface Version {
        int major();
        int minor();
        int patch();
    }
    
    /**
     * Test class with annotations
     */
    @Author(name = "Test Author", date = "2024-01-01")
    static class TestClass {
        @Author(name = "Method Author", date = "2024-01-02")
        public void testMethod() {
            System.out.println("Test method");
        }
        
        public void anotherMethod() {
            System.out.println("Another method");
        }
    }
}

