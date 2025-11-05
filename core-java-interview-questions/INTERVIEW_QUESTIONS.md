# Core Java Interview Questions - Complete List

## Beginner Level Questions

### 1. What is OOP? Explain its principles
**Answer:** Object-Oriented Programming is a programming paradigm based on objects and classes.

**Principles:**
- **Encapsulation**: Data hiding using access modifiers
- **Inheritance**: Code reuse through class hierarchy
- **Polymorphism**: Multiple forms (method overriding/overloading)
- **Abstraction**: Hiding implementation details

### 2. Difference between method overloading and overriding
**Answer:**
- **Overloading**: Same method name, different parameters (compile-time polymorphism)
- **Overriding**: Same method signature in child class (runtime polymorphism)

**Key Differences:**
| Overloading | Overriding |
|------------|------------|
| Same class | Parent-child classes |
| Different parameters | Same signature |
| Compile-time | Runtime |
| No inheritance needed | Requires inheritance |

### 3. What is inheritance? Types of inheritance
**Answer:** Inheritance allows a class to inherit properties and methods from another class.

**Types:**
1. **Single Inheritance**: One parent, one child
2. **Multilevel Inheritance**: Chain of inheritance
3. **Hierarchical Inheritance**: Multiple children, one parent
4. **Multiple Inheritance**: Not supported (interfaces can be used)

### 4. Explain polymorphism with examples
**Answer:** Polymorphism means "many forms".

**Types:**
1. **Compile-time** (Method overloading)
2. **Runtime** (Method overriding)

**Example:**
```java
Animal animal = new Dog(); // Runtime polymorphism
animal.makeSound(); // Calls Dog's makeSound()
```

### 5. What is encapsulation?
**Answer:** Encapsulation is data hiding using access modifiers (private, protected, public).

**Benefits:**
- Data security
- Controlled access
- Maintainability

### 6. Difference between abstract class and interface
**Answer:**

| Abstract Class | Interface |
|----------------|-----------|
| Can have concrete methods | Only abstract methods (Java 7) |
| Can have instance variables | Only constants (public static final) |
| Single inheritance | Multiple implementation |
| Constructor allowed | No constructor |
| Access modifiers allowed | Only public (Java 8) |

### 7. What is the difference between List and Set?
**Answer:**
- **List**: Ordered, allows duplicates, indexed access
- **Set**: Unordered (or sorted), no duplicates

**Examples:**
- List: ArrayList, LinkedList
- Set: HashSet, TreeSet, LinkedHashSet

### 8. Explain HashMap vs Hashtable
**Answer:**

| HashMap | Hashtable |
|---------|-----------|
| Not synchronized | Synchronized (thread-safe) |
| Allows null key/value | No null key/value |
| Fast | Slower |
| Iterator (fail-fast) | Enumeration (not fail-fast) |
| Java 1.2+ | Legacy class |

### 9. What is String immutability?
**Answer:** String objects are immutable - once created, cannot be changed.

**Benefits:**
- Thread-safe
- String pool optimization
- Security

**Example:**
```java
String str = "Hello";
str = str + " World"; // Creates new String object
```

### 10. Explain try-catch-finally
**Answer:** Exception handling mechanism.

- **try**: Code that might throw exception
- **catch**: Handles exception
- **finally**: Always executes (cleanup code)

**Note:** Try-with-resources (Java 7+) automatically closes resources.

## Intermediate Level Questions

### 11. How does HashMap work internally?
**Answer:** 
- Uses array of buckets (default size: 16)
- Uses hashCode() to find bucket
- Uses equals() to find exact key in bucket
- Collision handling: Linked list or tree (Java 8+)
- Load factor: 0.75 (default)
- Rehashing when size exceeds threshold

### 12. Difference between ArrayList and LinkedList
**Answer:**

| ArrayList | LinkedList |
|-----------|------------|
| Dynamic array | Doubly linked list |
| Fast random access | Slow random access |
| Slow insertion/deletion | Fast insertion/deletion |
| Better for get operations | Better for add/remove operations |

### 13. What are Generics? Why use them?
**Answer:** Generics provide type safety at compile-time.

**Benefits:**
- Type safety
- Code reuse
- No casting needed
- Better readability

**Example:**
```java
List<String> list = new ArrayList<>(); // Type-safe
```

### 14. Explain equals() and hashCode() contract
**Answer:**
**Contract:**
1. If two objects are equal, they must have same hashCode
2. If two objects have same hashCode, they may not be equal
3. hashCode() should be consistent

**Best Practice:** Always override both together.

### 15. What is the difference between Comparable and Comparator?
**Answer:**

| Comparable | Comparator |
|------------|------------|
| Natural ordering | Custom ordering |
| compareTo() method | compare() method |
| Implemented by class | External class |
| One sorting option | Multiple sorting options |

### 16. Explain String pool concept
**Answer:** String pool is a special memory area for String literals.

**Key Points:**
- String literals go to pool
- `new String()` creates new object
- `intern()` adds to pool or returns existing

**Example:**
```java
String s1 = "Hello"; // Pool
String s2 = "Hello"; // Same reference
String s3 = new String("Hello"); // New object
```

### 17. What is reflection? When to use it?
**Answer:** Reflection allows examining and modifying classes at runtime.

**Use Cases:**
- Frameworks (Spring, Hibernate)
- Testing frameworks (JUnit)
- IDE tools
- Dynamic class loading

**Drawback:** Performance overhead.

### 18. Explain serialization and deserialization
**Answer:** 
- **Serialization**: Converting object to byte stream
- **Deserialization**: Converting byte stream to object

**Requirements:**
- Class must implement Serializable
- Use ObjectOutputStream for serialization
- Use ObjectInputStream for deserialization

### 19. Shallow vs Deep cloning
**Answer:**

| Shallow Clone | Deep Clone |
|---------------|------------|
| Copies references | Copies entire object graph |
| Changes reflect in original | Independent copy |
| Faster | Slower |
| Default clone() | Custom implementation needed |

### 20. What is garbage collection? How does it work?
**Answer:** Automatic memory management in Java.

**Process:**
1. Mark: Identify unused objects
2. Sweep: Remove marked objects
3. Compact: Reorganize memory

**Types:**
- Serial GC
- Parallel GC
- G1 GC
- ZGC

## Advanced Level Questions

### 21. Explain JVM memory model
**Answer:** JVM memory divided into:
- **Method Area**: Class metadata
- **Heap**: Objects and arrays
  - Young Generation (Eden, Survivor)
  - Old Generation
- **Stack**: Method calls and local variables
- **PC Register**: Current instruction
- **Native Method Stack**: Native methods

### 22. How does class loading work in Java?
**Answer:** Three class loaders:
1. **Bootstrap**: Loads rt.jar
2. **Extension**: Loads extension classes
3. **Application**: Loads classpath classes

**Process:**
- Loading → Linking → Initialization

### 23. Explain design patterns (Singleton, Factory, Builder)
**Answer:**
- **Singleton**: One instance per JVM
- **Factory**: Creates objects without exposing creation logic
- **Builder**: Constructs complex objects step by step

### 24. What is SOLID principles?
**Answer:**
- **S**: Single Responsibility Principle
- **O**: Open/Closed Principle
- **L**: Liskov Substitution Principle
- **I**: Interface Segregation Principle
- **D**: Dependency Inversion Principle

### 25. Explain Java memory leaks and how to prevent them
**Answer:** Memory leaks occur when objects are not garbage collected.

**Common Causes:**
- Static collections
- Unclosed resources
- Listener references
- Inner classes

**Prevention:**
- Close resources properly
- Remove listeners
- Use WeakReference
- Avoid static collections

### 26. How does HashMap handle collisions?
**Answer:** 
- **Java 7**: Linked list in bucket
- **Java 8+**: Tree (if threshold > 8)
- Uses hashCode() and equals()

**Collision Resolution:**
- Chaining (linked list/tree)
- Load factor triggers rehashing

### 27. Explain generics type erasure
**Answer:** Type information removed at compile-time.

**At Runtime:**
```java
List<String> list1 = new ArrayList<>();
List<Integer> list2 = new ArrayList<>();
// Both are List at runtime
```

**Implications:**
- Cannot use instanceof with generics
- Cannot create arrays of parameterized types
- Type information lost at runtime

### 28. What is reflection performance impact?
**Answer:** Reflection is slower than direct calls.

**Reasons:**
- Method lookup overhead
- Security checks
- No compiler optimization

**Best Practice:** Cache reflection results, use sparingly.

### 29. Explain Java annotations internals
**Answer:** Annotations are metadata.

**Retention Policies:**
- SOURCE: Compile-time only
- CLASS: In class file (default)
- RUNTIME: Available at runtime

**Processing:**
- Compile-time: Annotation processors
- Runtime: Reflection API

### 30. How does JVM optimize code execution?
**Answer:** JIT (Just-In-Time) compilation.

**Optimizations:**
- Inlining
- Loop optimization
- Dead code elimination
- Escape analysis

**JVM Modes:**
- Interpreted mode
- C1 compiler (client)
- C2 compiler (server)

## Coding Problems

### 1. Implement equals() and hashCode()
**Solution:** Use Objects.hash() and Objects.equals()

### 2. Custom Comparator
**Solution:** Implement Comparator interface or use lambda

### 3. Deep Clone
**Solution:** Implement Serializable or custom clone method

### 4. Thread-safe Singleton
**Solution:** Double-checked locking or enum singleton

### 5. Custom Exception
**Solution:** Extend Exception or RuntimeException

### 6. Generic Stack
**Solution:** Use generics with ArrayList

### 7. Immutable Class
**Solution:** Final class, final fields, no setters

### 8. String Permutation
**Solution:** Recursion or iterative approach

### 9. LRU Cache
**Solution:** Use LinkedHashMap with access order

### 10. Design Patterns
**Solution:** Implement Singleton, Factory, Builder patterns

