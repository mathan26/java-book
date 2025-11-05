package com.example.corejava.serialization;

import java.io.*;

/**
 * Serialization Examples
 * 
 * Demonstrates Java Serialization:
 * - Serializable interface
 * - Externalizable interface
 * - Custom serialization
 * - Serialization versioning
 * - Transient keyword
 */
public class SerializationExamples {
    
    public static void main(String[] args) {
        System.out.println("=== Serialization Examples ===\n");
        
        // Example 1: Basic serialization
        example1_BasicSerialization();
        
        // Example 2: Transient keyword
        example2_TransientKeyword();
        
        // Example 3: Custom serialization
        example3_CustomSerialization();
        
        // Example 4: Serialization versioning
        example4_SerializationVersioning();
        
        // Example 5: Externalizable interface
        example5_Externalizable();
        
        // Example 6: Serialization with inheritance
        example6_SerializationInheritance();
    }
    
    /**
     * Example 1: Basic serialization
     */
    private static void example1_BasicSerialization() {
        System.out.println("Example 1: Basic Serialization");
        System.out.println("------------------------------");
        
        try {
            // Serialize
            Person person = new Person("John", 25, "john@example.com");
            FileOutputStream fileOut = new FileOutputStream("person.ser");
            ObjectOutputStream out = new ObjectOutputStream(fileOut);
            out.writeObject(person);
            out.close();
            fileOut.close();
            System.out.println("Serialized: " + person);
            
            // Deserialize
            FileInputStream fileIn = new FileInputStream("person.ser");
            ObjectInputStream in = new ObjectInputStream(fileIn);
            Person deserializedPerson = (Person) in.readObject();
            in.close();
            fileIn.close();
            System.out.println("Deserialized: " + deserializedPerson);
            
            // Clean up
            new File("person.ser").delete();
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    /**
     * Example 2: Transient keyword
     */
    private static void example2_TransientKeyword() {
        System.out.println("Example 2: Transient Keyword");
        System.out.println("---------------------------");
        
        try {
            // Serialize
            Student student = new Student("Jane", 22, "password123");
            System.out.println("Before serialization - Password: " + student.getPassword());
            
            FileOutputStream fileOut = new FileOutputStream("student.ser");
            ObjectOutputStream out = new ObjectOutputStream(fileOut);
            out.writeObject(student);
            out.close();
            fileOut.close();
            
            // Deserialize
            FileInputStream fileIn = new FileInputStream("student.ser");
            ObjectInputStream in = new ObjectInputStream(fileIn);
            Student deserializedStudent = (Student) in.readObject();
            in.close();
            fileIn.close();
            
            System.out.println("After deserialization - Password: " + deserializedStudent.getPassword());
            System.out.println("Password is null because it's transient");
            
            // Clean up
            new File("student.ser").delete();
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    /**
     * Example 3: Custom serialization
     */
    private static void example3_CustomSerialization() {
        System.out.println("Example 3: Custom Serialization");
        System.out.println("-------------------------------");
        
        try {
            // Serialize
            CustomPerson person = new CustomPerson("Bob", 30);
            System.out.println("Before serialization: " + person);
            
            FileOutputStream fileOut = new FileOutputStream("custom.ser");
            ObjectOutputStream out = new ObjectOutputStream(fileOut);
            out.writeObject(person);
            out.close();
            fileOut.close();
            
            // Deserialize
            FileInputStream fileIn = new FileInputStream("custom.ser");
            ObjectInputStream in = new ObjectInputStream(fileIn);
            CustomPerson deserialized = (CustomPerson) in.readObject();
            in.close();
            fileIn.close();
            
            System.out.println("After deserialization: " + deserialized);
            
            // Clean up
            new File("custom.ser").delete();
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    /**
     * Example 4: Serialization versioning
     */
    private static void example4_SerializationVersioning() {
        System.out.println("Example 4: Serialization Versioning");
        System.out.println("------------------------------------");
        
        System.out.println("serialVersionUID is used for versioning:");
        System.out.println("- If serialVersionUID matches, deserialization succeeds");
        System.out.println("- If serialVersionUID doesn't match, InvalidClassException");
        System.out.println("- Always declare serialVersionUID for compatibility");
        
        System.out.println();
    }
    
    /**
     * Example 5: Externalizable interface
     */
    private static void example5_Externalizable() {
        System.out.println("Example 5: Externalizable Interface");
        System.out.println("-----------------------------------");
        
        try {
            // Serialize
            ExternalizablePerson person = new ExternalizablePerson("Alice", 28);
            System.out.println("Before serialization: " + person);
            
            FileOutputStream fileOut = new FileOutputStream("external.ser");
            ObjectOutputStream out = new ObjectOutputStream(fileOut);
            out.writeObject(person);
            out.close();
            fileOut.close();
            
            // Deserialize
            FileInputStream fileIn = new FileInputStream("external.ser");
            ObjectInputStream in = new ObjectInputStream(fileIn);
            ExternalizablePerson deserialized = (ExternalizablePerson) in.readObject();
            in.close();
            fileIn.close();
            
            System.out.println("After deserialization: " + deserialized);
            
            // Clean up
            new File("external.ser").delete();
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    /**
     * Example 6: Serialization with inheritance
     */
    private static void example6_SerializationInheritance() {
        System.out.println("Example 6: Serialization with Inheritance");
        System.out.println("-----------------------------------------");
        
        System.out.println("Serialization rules with inheritance:");
        System.out.println("1. If parent is Serializable, child is automatically Serializable");
        System.out.println("2. If parent is not Serializable, parent must have no-arg constructor");
        System.out.println("3. Parent fields are not serialized if parent is not Serializable");
        
        System.out.println();
    }
    
    // ==================== Supporting Classes ====================
    
    /**
     * Person class implementing Serializable
     */
    static class Person implements Serializable {
        private static final long serialVersionUID = 1L;
        private String name;
        private int age;
        private String email;
        
        public Person(String name, int age, String email) {
            this.name = name;
            this.age = age;
            this.email = email;
        }
        
        public String getName() { return name; }
        public int getAge() { return age; }
        public String getEmail() { return email; }
        
        @Override
        public String toString() {
            return "Person{name='" + name + "', age=" + age + ", email='" + email + "'}";
        }
    }
    
    /**
     * Student class with transient field
     */
    static class Student implements Serializable {
        private static final long serialVersionUID = 1L;
        private String name;
        private int age;
        private transient String password; // Won't be serialized
        
        public Student(String name, int age, String password) {
            this.name = name;
            this.age = age;
            this.password = password;
        }
        
        public String getName() { return name; }
        public int getAge() { return age; }
        public String getPassword() { return password; }
        
        @Override
        public String toString() {
            return "Student{name='" + name + "', age=" + age + "}";
        }
    }
    
    /**
     * CustomPerson with custom serialization
     */
    static class CustomPerson implements Serializable {
        private static final long serialVersionUID = 1L;
        private String name;
        private int age;
        private transient String fullInfo; // Computed field
        
        public CustomPerson(String name, int age) {
            this.name = name;
            this.age = age;
            this.fullInfo = name + " (" + age + ")";
        }
        
        private void writeObject(ObjectOutputStream out) throws IOException {
            out.defaultWriteObject();
            System.out.println("Custom writeObject called");
        }
        
        private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
            in.defaultReadObject();
            this.fullInfo = name + " (" + age + ")"; // Recompute
            System.out.println("Custom readObject called");
        }
        
        @Override
        public String toString() {
            return "CustomPerson{name='" + name + "', age=" + age + ", fullInfo='" + fullInfo + "'}";
        }
    }
    
    /**
     * ExternalizablePerson implementing Externalizable
     */
    static class ExternalizablePerson implements Externalizable {
        private String name;
        private int age;
        
        public ExternalizablePerson() {
            // No-arg constructor required
        }
        
        public ExternalizablePerson(String name, int age) {
            this.name = name;
            this.age = age;
        }
        
        @Override
        public void writeExternal(ObjectOutput out) throws IOException {
            out.writeObject(name);
            out.writeInt(age);
            System.out.println("Custom writeExternal called");
        }
        
        @Override
        public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
            name = (String) in.readObject();
            age = in.readInt();
            System.out.println("Custom readExternal called");
        }
        
        @Override
        public String toString() {
            return "ExternalizablePerson{name='" + name + "', age=" + age + "}";
        }
    }
}

