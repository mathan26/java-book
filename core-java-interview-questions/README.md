# Core Java Interview Questions - Complete Guide

A comprehensive collection of Core Java interview questions and coding examples covering beginner to advanced topics.

## 📚 Topics Covered

### 1. OOP Concepts (Object-Oriented Programming)
- Inheritance
- Polymorphism (Runtime and Compile-time)
- Encapsulation
- Abstraction
- Method Overriding and Overloading
- Constructor chaining
- Super keyword

### 2. Collections Framework
- List (ArrayList, LinkedList, Vector)
- Set (HashSet, LinkedHashSet, TreeSet)
- Map (HashMap, LinkedHashMap, TreeMap, Hashtable)
- Queue (PriorityQueue, ArrayDeque)
- Iterators and Iterable
- Comparable and Comparator

### 3. Generics
- Generic classes and methods
- Wildcards (?, ? extends, ? super)
- Type erasure
- Bounded type parameters
- Generic interfaces

### 4. Exception Handling
- Checked vs Unchecked exceptions
- Try-catch-finally
- Try-with-resources
- Custom exceptions
- Exception hierarchy
- Best practices

### 5. String Handling
- String, StringBuffer, StringBuilder
- String immutability
- String pool
- String methods
- Performance considerations

### 6. Object Class Methods
- equals() and hashCode()
- toString()
- clone()
- finalize()
- getClass()
- wait(), notify(), notifyAll()

### 7. Comparable and Comparator
- Natural ordering
- Custom sorting
- Multiple criteria sorting
- Lambda expressions with sorting

### 8. Reflection
- Class reflection
- Method reflection
- Field reflection
- Constructor reflection
- Dynamic object creation

### 9. Annotations
- Built-in annotations
- Custom annotations
- Annotation retention
- Runtime annotations
- Meta-annotations

### 10. Inner Classes and Nested Classes
- Member Inner Class
- Static Nested Class
- Local Inner Class
- Anonymous Inner Class
- Lambda expressions

### 11. Serialization
- Serializable interface
- Externalizable interface
- Custom serialization
- Serialization versioning
- Transient keyword

### 12. Cloning
- Shallow clone
- Deep clone
- Cloneable interface
- Copy constructors

### 13. Memory Management
- Heap and Stack
- Garbage Collection
- Memory leaks
- Finalize method
- Weak references

### 14. Java Keywords
- static
- final
- abstract
- synchronized
- volatile
- transient
- native

### 15. Advanced Topics
- JVM internals
- Class loading
- Design Patterns
- SOLID principles
- Immutability
- Singleton pattern variations

## 🚀 How to Run

### Prerequisites
- Java 11 or higher
- Maven 3.6+ (optional, for building)

### Running Examples

#### Option 1: Using Maven
```bash
# Navigate to project directory
cd core-java-interview-questions

# Compile the project
mvn compile

# Run specific example
mvn exec:java -Dexec.mainClass="com.example.corejava.oop.OOPConcepts"
mvn exec:java -Dexec.mainClass="com.example.corejava.collections.CollectionsExamples"
mvn exec:java -Dexec.mainClass="com.example.corejava.generics.GenericsExamples"
mvn exec:java -Dexec.mainClass="com.example.corejava.exception.ExceptionHandlingExamples"
mvn exec:java -Dexec.mainClass="com.example.corejava.string.StringHandlingExamples"
mvn exec:java -Dexec.mainClass="com.example.corejava.object.ObjectMethodsExamples"
mvn exec:java -Dexec.mainClass="com.example.corejava.comparable.ComparableComparatorExamples"
mvn exec:java -Dexec.mainClass="com.example.corejava.reflection.ReflectionExamples"
mvn exec:java -Dexec.mainClass="com.example.corejava.annotations.AnnotationsExamples"
mvn exec:java -Dexec.mainClass="com.example.corejava.innerclass.InnerClassExamples"
mvn exec:java -Dexec.mainClass="com.example.corejava.serialization.SerializationExamples"
mvn exec:java -Dexec.mainClass="com.example.corejava.memory.MemoryManagementExamples"
mvn exec:java -Dexec.mainClass="com.example.corejava.advanced.AdvancedTopicsExamples"
```

#### Option 2: Using IDE
1. Open the project in your IDE (IntelliJ IDEA, Eclipse, VS Code)
2. Navigate to the main class
3. Right-click and select "Run"

#### Option 3: Using javac and java
```bash
# Compile all Java files
javac -d target/classes src/main/java/com/example/corejava/**/*.java

# Run specific example
java -cp target/classes com.example.corejava.oop.OOPConcepts
```

## 🎯 Most Asked Interview Questions

### Beginner Level
1. What is OOP? Explain its principles
2. Difference between method overloading and overriding
3. What is inheritance? Types of inheritance
4. Explain polymorphism with examples
5. What is encapsulation?
6. Difference between abstract class and interface
7. What is the difference between List and Set?
8. Explain HashMap vs Hashtable
9. What is String immutability?
10. Explain try-catch-finally

### Intermediate Level
11. How does HashMap work internally?
12. Difference between ArrayList and LinkedList
13. What are Generics? Why use them?
14. Explain equals() and hashCode() contract
15. What is the difference between Comparable and Comparator?
16. Explain String pool concept
17. What is reflection? When to use it?
18. Explain serialization and deserialization
19. Shallow vs Deep cloning
20. What is garbage collection? How does it work?

### Advanced Level
21. Explain JVM memory model
22. How does class loading work in Java?
23. Explain design patterns (Singleton, Factory, Builder)
24. What is SOLID principles?
25. Explain Java memory leaks and how to prevent them
26. How does HashMap handle collisions?
27. Explain generics type erasure
28. What is reflection performance impact?
29. Explain Java annotations internals
30. How does JVM optimize code execution?

## 💡 Common Coding Problems

1. **Implement equals() and hashCode()** - Correct implementation
2. **Custom Comparator** - Multiple sorting criteria
3. **Deep Clone** - Implement deep cloning
4. **Thread-safe Singleton** - Multiple singleton patterns
5. **Custom Exception** - Create and use custom exceptions
6. **Generic Stack** - Implement generic data structure
7. **Immutable Class** - Create immutable class
8. **String Permutation** - Find all permutations
9. **LRU Cache** - Implement using LinkedHashMap
10. **Design Patterns** - Implement common patterns

## 📁 Project Structure

```
core-java-interview-questions/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── example/
│                   └── corejava/
│                       ├── oop/
│                       │   └── OOPConcepts.java
│                       ├── collections/
│                       │   └── CollectionsExamples.java
│                       ├── generics/
│                       │   └── GenericsExamples.java
│                       ├── exception/
│                       │   └── ExceptionHandlingExamples.java
│                       ├── string/
│                       │   └── StringHandlingExamples.java
│                       ├── object/
│                       │   └── ObjectMethodsExamples.java
│                       ├── comparable/
│                       │   └── ComparableComparatorExamples.java
│                       ├── reflection/
│                       │   └── ReflectionExamples.java
│                       ├── annotations/
│                       │   └── AnnotationsExamples.java
│                       ├── innerclass/
│                       │   └── InnerClassExamples.java
│                       ├── serialization/
│                       │   └── SerializationExamples.java
│                       ├── memory/
│                       │   └── MemoryManagementExamples.java
│                       └── advanced/
│                           └── AdvancedTopicsExamples.java
├── pom.xml
├── README.md
├── INTERVIEW_QUESTIONS.md
└── QUICK_START.md
```

## 🔧 Key Features

- ✅ Executable examples
- ✅ Clear explanations
- ✅ Sample output
- ✅ Real-world scenarios
- ✅ Interview questions
- ✅ Coding problems
- ✅ Beginner to Advanced
- ✅ Best practices
- ✅ Performance considerations
- ✅ Common pitfalls

## 📝 Notes

- All examples use Java 11+ features
- Each example can be run independently
- Output is printed to console for easy understanding
- Examples demonstrate both correct and incorrect patterns
- Best practices and anti-patterns included

## 🎓 Learning Path

1. **Start with OOP Concepts** - Understand object-oriented fundamentals
2. **Learn Collections** - Master data structures
3. **Study Generics** - Type safety
4. **Master Exception Handling** - Error management
5. **Understand String Handling** - String operations
6. **Learn Object Methods** - equals, hashCode, toString
7. **Explore Sorting** - Comparable and Comparator
8. **Study Reflection** - Dynamic programming
9. **Learn Annotations** - Metadata programming
10. **Advanced Topics** - JVM, Memory, Design Patterns

## 🤝 Contributing

Feel free to add more examples or improve existing ones!

## 📄 License

This project is for educational purposes.

