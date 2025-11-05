package com.example.corejava.reflection;

import java.lang.reflect.*;

/**
 * Reflection Examples
 * 
 * Demonstrates Java Reflection:
 * - Class reflection
 * - Method reflection
 * - Field reflection
 * - Constructor reflection
 * - Dynamic object creation
 * - Accessing private members
 */
public class ReflectionExamples {
    
    public static void main(String[] args) {
        System.out.println("=== Reflection Examples ===\n");
        
        // Example 1: Class reflection
        example1_ClassReflection();
        
        // Example 2: Method reflection
        example2_MethodReflection();
        
        // Example 3: Field reflection
        example3_FieldReflection();
        
        // Example 4: Constructor reflection
        example4_ConstructorReflection();
        
        // Example 5: Dynamic object creation
        example5_DynamicObjectCreation();
        
        // Example 6: Accessing private members
        example6_AccessPrivateMembers();
    }
    
    /**
     * Example 1: Class reflection
     */
    private static void example1_ClassReflection() {
        System.out.println("Example 1: Class Reflection");
        System.out.println("--------------------------");
        
        try {
            Class<?> clazz = Class.forName("com.example.corejava.reflection.ReflectionExamples$Student");
            
            System.out.println("Class name: " + clazz.getName());
            System.out.println("Simple name: " + clazz.getSimpleName());
            System.out.println("Package: " + clazz.getPackage());
            System.out.println("Superclass: " + clazz.getSuperclass());
            System.out.println("Is interface: " + clazz.isInterface());
            System.out.println("Is array: " + clazz.isArray());
            
            // Get interfaces
            Class<?>[] interfaces = clazz.getInterfaces();
            System.out.println("Interfaces: " + java.util.Arrays.toString(interfaces));
            
            // Get modifiers
            int modifiers = clazz.getModifiers();
            System.out.println("Modifiers: " + Modifier.toString(modifiers));
            
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        
        System.out.println();
    }
    
    /**
     * Example 2: Method reflection
     */
    private static void example2_MethodReflection() {
        System.out.println("Example 2: Method Reflection");
        System.out.println("---------------------------");
        
        try {
            Class<?> clazz = Student.class;
            
            // Get all public methods
            Method[] methods = clazz.getMethods();
            System.out.println("Public methods:");
            for (Method method : methods) {
                System.out.println("  " + method.getName() + "(" + 
                    java.util.Arrays.toString(method.getParameterTypes()) + ")");
            }
            
            // Get declared methods (including private)
            Method[] declaredMethods = clazz.getDeclaredMethods();
            System.out.println("\nDeclared methods (including private):");
            for (Method method : declaredMethods) {
                System.out.println("  " + method.getName());
            }
            
            // Invoke method
            Student student = new Student("John", 25);
            Method getNameMethod = clazz.getMethod("getName");
            String name = (String) getNameMethod.invoke(student);
            System.out.println("\nInvoked getName(): " + name);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        System.out.println();
    }
    
    /**
     * Example 3: Field reflection
     */
    private static void example3_FieldReflection() {
        System.out.println("Example 3: Field Reflection");
        System.out.println("--------------------------");
        
        try {
            Class<?> clazz = Student.class;
            
            // Get all fields
            Field[] fields = clazz.getDeclaredFields();
            System.out.println("Fields:");
            for (Field field : fields) {
                System.out.println("  " + Modifier.toString(field.getModifiers()) + 
                    " " + field.getType().getSimpleName() + " " + field.getName());
            }
            
            // Get and set field value
            Student student = new Student("John", 25);
            Field nameField = clazz.getDeclaredField("name");
            nameField.setAccessible(true); // Access private field
            String oldName = (String) nameField.get(student);
            System.out.println("Old name: " + oldName);
            
            nameField.set(student, "Jane");
            System.out.println("New name: " + student.getName());
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        System.out.println();
    }
    
    /**
     * Example 4: Constructor reflection
     */
    private static void example4_ConstructorReflection() {
        System.out.println("Example 4: Constructor Reflection");
        System.out.println("-------------------------------");
        
        try {
            Class<?> clazz = Student.class;
            
            // Get all constructors
            Constructor<?>[] constructors = clazz.getDeclaredConstructors();
            System.out.println("Constructors:");
            for (Constructor<?> constructor : constructors) {
                System.out.println("  " + constructor.getName() + "(" + 
                    java.util.Arrays.toString(constructor.getParameterTypes()) + ")");
            }
            
            // Create object using reflection
            Constructor<?> constructor = clazz.getConstructor(String.class, int.class);
            Student student = (Student) constructor.newInstance("Bob", 30);
            System.out.println("\nCreated student using reflection: " + student);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        System.out.println();
    }
    
    /**
     * Example 5: Dynamic object creation
     */
    private static void example5_DynamicObjectCreation() {
        System.out.println("Example 5: Dynamic Object Creation");
        System.out.println("--------------------------------");
        
        try {
            // Create object dynamically
            Class<?> clazz = Class.forName("com.example.corejava.reflection.ReflectionExamples$Student");
            Object obj = clazz.getDeclaredConstructor(String.class, int.class)
                    .newInstance("Alice", 22);
            
            System.out.println("Dynamically created object: " + obj);
            
            // Call method dynamically
            Method method = clazz.getMethod("getName");
            String result = (String) method.invoke(obj);
            System.out.println("Called getName() dynamically: " + result);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        System.out.println();
    }
    
    /**
     * Example 6: Accessing private members
     */
    private static void example6_AccessPrivateMembers() {
        System.out.println("Example 6: Accessing Private Members");
        System.out.println("-----------------------------------");
        
        try {
            Student student = new Student("John", 25);
            
            // Access private field
            Field privateField = Student.class.getDeclaredField("name");
            privateField.setAccessible(true);
            String name = (String) privateField.get(student);
            System.out.println("Accessed private field 'name': " + name);
            
            // Access private method
            Method privateMethod = Student.class.getDeclaredMethod("privateMethod");
            privateMethod.setAccessible(true);
            privateMethod.invoke(student);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        System.out.println();
    }
    
    // ==================== Supporting Classes ====================
    
    /**
     * Student class for reflection examples
     */
    static class Student {
        private String name;
        private int age;
        
        public Student(String name, int age) {
            this.name = name;
            this.age = age;
        }
        
        public String getName() {
            return name;
        }
        
        public void setName(String name) {
            this.name = name;
        }
        
        public int getAge() {
            return age;
        }
        
        public void setAge(int age) {
            this.age = age;
        }
        
        private void privateMethod() {
            System.out.println("This is a private method accessed via reflection");
        }
        
        @Override
        public String toString() {
            return "Student{name='" + name + "', age=" + age + "}";
        }
    }
}

