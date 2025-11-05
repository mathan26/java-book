# Java 8 Interview Questions with Answers

## Table of Contents
1. [Lambda Expressions](#lambda-expressions)
2. [Streams API](#streams-api)
3. [Functional Interfaces](#functional-interfaces)
4. [Optional](#optional)
5. [Date/Time API](#datetime-api)
6. [Parallel Streams](#parallel-streams)
7. [CompletableFuture](#completablefuture)
8. [Default Methods](#default-methods)

---

## Lambda Expressions

### Q1: What is a Lambda Expression?

**Answer:**
A lambda expression is an anonymous function that provides a concise way to represent a method interface. It enables functional programming in Java.

**Syntax:**
```java
(parameters) -> expression
// or
(parameters) -> { statements; }
```

**Example:**
```java
// Old way
Runnable r = new Runnable() {
    @Override
    public void run() {
        System.out.println("Hello");
    }
};

// Lambda way
Runnable r = () -> System.out.println("Hello");
```

### Q2: What are the benefits of Lambda Expressions?

**Answer:**
- **Concise code**: Reduces boilerplate code
- **Functional programming**: Enables functional programming style
- **Readability**: More readable code
- **Collections API**: Works seamlessly with Streams API

### Q3: What is a Functional Interface?

**Answer:**
A functional interface is an interface with exactly one abstract method. Lambda expressions can be used to implement functional interfaces.

**Example:**
```java
@FunctionalInterface
interface Calculator {
    int calculate(int a, int b);
}

Calculator add = (a, b) -> a + b;
```

---

## Streams API

### Q4: What is a Stream in Java 8?

**Answer:**
A Stream is a sequence of elements supporting sequential and parallel aggregate operations. It's not a data structure but a pipeline of operations.

**Characteristics:**
- Not a data structure
- Functional in nature
- Lazy evaluation
- Can be consumed only once

**Example:**
```java
List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
names.stream()
    .filter(name -> name.length() > 3)
    .forEach(System.out::println);
```

### Q5: What is the difference between map() and flatMap()?

**Answer:**

**map()**: Transforms each element to another element
```java
List<String> words = Arrays.asList("Hello", "World");
List<Integer> lengths = words.stream()
    .map(String::length)
    .collect(Collectors.toList());
// Result: [5, 5]
```

**flatMap()**: Transforms each element to a stream and flattens the result
```java
List<List<String>> nested = Arrays.asList(
    Arrays.asList("Hello", "World"),
    Arrays.asList("Java", "8")
);
List<String> flat = nested.stream()
    .flatMap(List::stream)
    .collect(Collectors.toList());
// Result: [Hello, World, Java, 8]
```

### Q6: What is the difference between filter() and findFirst()?

**Answer:**

**filter()**: Returns a stream of all matching elements
```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
List<Integer> even = numbers.stream()
    .filter(n -> n % 2 == 0)
    .collect(Collectors.toList());
// Result: [2, 4]
```

**findFirst()**: Returns an Optional of the first matching element
```java
Optional<Integer> firstEven = numbers.stream()
    .filter(n -> n % 2 == 0)
    .findFirst();
// Result: Optional[2]
```

### Q7: Explain the Stream pipeline operations.

**Answer:**
Stream operations are divided into:
1. **Intermediate operations**: Return a stream (lazy)
   - filter(), map(), sorted(), distinct(), etc.
2. **Terminal operations**: Produce a result (eager)
   - collect(), forEach(), reduce(), findFirst(), etc.

**Example:**
```java
List<String> result = list.stream()        // Source
    .filter(s -> s.length() > 3)          // Intermediate
    .map(String::toUpperCase)             // Intermediate
    .sorted()                             // Intermediate
    .collect(Collectors.toList());        // Terminal
```

---

## Functional Interfaces

### Q8: What are the built-in functional interfaces in Java 8?

**Answer:**

1. **Predicate<T>**: Takes one argument, returns boolean
   ```java
   Predicate<Integer> isEven = n -> n % 2 == 0;
   ```

2. **Function<T, R>**: Takes one argument, returns result
   ```java
   Function<String, Integer> length = String::length;
   ```

3. **Consumer<T>**: Takes one argument, returns void
   ```java
   Consumer<String> print = System.out::println;
   ```

4. **Supplier<T>**: Takes no argument, returns result
   ```java
   Supplier<Double> random = Math::random;
   ```

5. **BiFunction<T, U, R>**: Takes two arguments, returns result
   ```java
   BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;
   ```

### Q9: What is the difference between Predicate and Function?

**Answer:**

**Predicate**: Returns boolean, used for filtering
```java
Predicate<Integer> isEven = n -> n % 2 == 0;
list.stream().filter(isEven).collect(Collectors.toList());
```

**Function**: Transforms input to output, used for mapping
```java
Function<String, Integer> length = String::length;
list.stream().map(length).collect(Collectors.toList());
```

---

## Optional

### Q10: What is Optional and why should we use it?

**Answer:**
Optional is a container object that may or may not contain a value. It helps avoid NullPointerException.

**Benefits:**
- Explicit null handling
- Prevents NullPointerException
- Encourages better API design
- Makes code more readable

**Example:**
```java
Optional<String> name = Optional.of("John");
name.ifPresent(System.out::println);

Optional<String> empty = Optional.empty();
String value = empty.orElse("Default");
```

### Q11: What is the difference between orElse() and orElseGet()?

**Answer:**

**orElse()**: Always executes the default value expression
```java
String value = optional.orElse(getDefaultValue()); // Always calls getDefaultValue()
```

**orElseGet()**: Only executes if Optional is empty (lazy evaluation)
```java
String value = optional.orElseGet(() -> getDefaultValue()); // Only if empty
```

### Q12: How do you chain Optional operations?

**Answer:**
```java
Optional<String> result = Optional.of("  hello  ")
    .map(String::trim)
    .map(String::toUpperCase)
    .filter(s -> s.length() > 3);
```

---

## Date/Time API

### Q13: What are the advantages of the new Date/Time API?

**Answer:**
- **Immutable**: Thread-safe
- **Clear API**: Easy to understand
- **Timezone support**: Built-in timezone handling
- **Period and Duration**: For date/time differences
- **Better design**: More intuitive than old Date class

**Example:**
```java
LocalDate today = LocalDate.now();
LocalDate tomorrow = today.plusDays(1);
```

### Q14: What is the difference between LocalDate and LocalDateTime?

**Answer:**

**LocalDate**: Represents a date without time
```java
LocalDate date = LocalDate.of(2024, 1, 15);
```

**LocalDateTime**: Represents both date and time
```java
LocalDateTime dateTime = LocalDateTime.of(2024, 1, 15, 14, 30);
```

### Q15: What is the difference between Period and Duration?

**Answer:**

**Period**: For date-based differences (years, months, days)
```java
Period period = Period.between(date1, date2);
```

**Duration**: For time-based differences (hours, minutes, seconds)
```java
Duration duration = Duration.between(time1, time2);
```

---

## Parallel Streams

### Q16: What is a Parallel Stream?

**Answer:**
A parallel stream divides work into multiple threads for faster processing on multi-core systems.

**Example:**
```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
long sum = numbers.parallelStream()
    .mapToInt(Integer::intValue)
    .sum();
```

### Q17: When should you use Parallel Streams?

**Answer:**
- ✅ Large datasets (10000+ elements)
- ✅ CPU-intensive operations
- ✅ Independent operations
- ❌ Avoid for small datasets
- ❌ Avoid for I/O operations
- ❌ Avoid when order matters

---

## CompletableFuture

### Q18: What is CompletableFuture?

**Answer:**
CompletableFuture represents a future result of an asynchronous computation. It provides a way to write non-blocking, asynchronous code.

**Example:**
```java
CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
    return "Hello";
});

String result = future.get();
```

### Q19: How do you chain CompletableFuture operations?

**Answer:**
```java
CompletableFuture<String> future = CompletableFuture
    .supplyAsync(() -> "Hello")
    .thenApply(s -> s + " World")
    .thenApply(String::toUpperCase);
```

### Q20: How do you combine multiple CompletableFutures?

**Answer:**
```java
CompletableFuture<String> future1 = CompletableFuture.supplyAsync(() -> "Hello");
CompletableFuture<String> future2 = CompletableFuture.supplyAsync(() -> "World");

CompletableFuture<String> combined = future1
    .thenCombine(future2, (s1, s2) -> s1 + " " + s2);
```

---

## Default Methods

### Q21: What are Default Methods in Interfaces?

**Answer:**
Default methods allow interfaces to have method implementations. They provide backward compatibility.

**Example:**
```java
interface Vehicle {
    default void start() {
        System.out.println("Vehicle starting...");
    }
}
```

### Q22: What happens if a class implements two interfaces with the same default method?

**Answer:**
The class must override the default method to resolve the conflict.

```java
interface A {
    default void method() { }
}

interface B {
    default void method() { }
}

class C implements A, B {
    @Override
    public void method() {
        // Must override to resolve conflict
    }
}
```

---

## Coding Problems

### Q23: How do you find the highest paid employee using Streams?

**Answer:**
```java
Optional<Employee> highestPaid = employees.stream()
    .max(Comparator.comparing(Employee::getSalary));
```

### Q24: How do you group employees by department?

**Answer:**
```java
Map<String, List<Employee>> byDepartment = employees.stream()
    .collect(Collectors.groupingBy(Employee::getDepartment));
```

### Q25: How do you calculate average salary by department?

**Answer:**
```java
Map<String, Double> avgSalary = employees.stream()
    .collect(Collectors.groupingBy(
        Employee::getDepartment,
        Collectors.averagingDouble(Employee::getSalary)
    ));
```

---

## Summary

This comprehensive guide covers all major Java 8 features with practical examples. Practice these concepts to excel in Java 8 interviews!

