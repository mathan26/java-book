# Core Java Interview Questions - Quick Start Guide

## 🚀 Quick Start

### Prerequisites
- Java 11 or higher
- Maven 3.6+ (optional)

### Running Examples

#### Option 1: Using Maven
```bash
cd core-java-interview-questions
mvn compile
mvn exec:java -Dexec.mainClass="com.example.corejava.oop.OOPConcepts"
```

#### Option 2: Using IDE
1. Open project in IntelliJ IDEA / Eclipse
2. Navigate to any example class
3. Right-click → Run

#### Option 3: Direct Java
```bash
javac -d target/classes src/main/java/com/example/corejava/**/*.java
java -cp target/classes com.example.corejava.oop.OOPConcepts
```

## 📚 Example Classes

### OOP Concepts
- `OOPConcepts.java` - Inheritance, Polymorphism, Encapsulation, Abstraction

### Collections Framework
- `CollectionsExamples.java` - List, Set, Map, Queue, Iterator

### Generics
- `GenericsExamples.java` - Generic classes, methods, wildcards

### Exception Handling
- `ExceptionHandlingExamples.java` - Try-catch-finally, Custom exceptions

### String Handling
- `StringHandlingExamples.java` - String, StringBuffer, StringBuilder

### Object Methods
- `ObjectMethodsExamples.java` - equals, hashCode, toString, clone

### Comparable and Comparator
- `ComparableComparatorExamples.java` - Sorting, Custom comparators

### Reflection
- `ReflectionExamples.java` - Class, Method, Field reflection

### Annotations
- `AnnotationsExamples.java` - Custom annotations, Runtime processing

### Inner Classes
- `InnerClassExamples.java` - Member, Static, Local, Anonymous inner classes

### Serialization
- `SerializationExamples.java` - Serializable, Externalizable, Custom serialization

### Memory Management
- `MemoryManagementExamples.java` - Heap, Stack, GC, Memory leaks

### Advanced Topics
- `AdvancedTopicsExamples.java` - Design Patterns, SOLID, Immutability

## 🎯 Learning Path

1. **Start Here**: `OOPConcepts.java`
2. **Collections**: `CollectionsExamples.java`
3. **Generics**: `GenericsExamples.java`
4. **Exception Handling**: `ExceptionHandlingExamples.java`
5. **String Handling**: `StringHandlingExamples.java`
6. **Object Methods**: `ObjectMethodsExamples.java`
7. **Sorting**: `ComparableComparatorExamples.java`
8. **Reflection**: `ReflectionExamples.java`
9. **Advanced Topics**: `AdvancedTopicsExamples.java`

## 💡 Tips

- Run examples one by one
- Modify code to understand better
- Check output carefully
- Try breaking examples to see errors
- Experiment with different scenarios
- Review INTERVIEW_QUESTIONS.md for detailed Q&A

## 📝 Notes

- All examples are standalone and runnable
- Some examples create temporary files (serialization)
- Output may vary based on JVM
- Examples demonstrate both correct and incorrect patterns
- Best practices included throughout

