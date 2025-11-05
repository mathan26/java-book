package com.example.corejava.oop;

/**
 * OOP Concepts Examples
 * 
 * Demonstrates Object-Oriented Programming concepts:
 * - Inheritance
 * - Polymorphism (Runtime and Compile-time)
 * - Encapsulation
 * - Abstraction
 * - Method Overriding and Overloading
 * - Constructor chaining
 * - Super keyword
 */
public class OOPConcepts {
    
    public static void main(String[] args) {
        System.out.println("=== OOP Concepts Examples ===\n");
        
        // Example 1: Inheritance
        example1_Inheritance();
        
        // Example 2: Method Overriding (Runtime Polymorphism)
        example2_MethodOverriding();
        
        // Example 3: Method Overloading (Compile-time Polymorphism)
        example3_MethodOverloading();
        
        // Example 4: Encapsulation
        example4_Encapsulation();
        
        // Example 5: Abstraction
        example5_Abstraction();
        
        // Example 6: Constructor Chaining
        example6_ConstructorChaining();
        
        // Example 7: Super keyword
        example7_SuperKeyword();
        
        // Example 8: Interface and Abstract Class
        example8_InterfaceVsAbstractClass();
    }
    
    /**
     * Example 1: Inheritance - Child class inherits from parent
     */
    private static void example1_Inheritance() {
        System.out.println("Example 1: Inheritance");
        System.out.println("---------------------");
        
        Dog dog = new Dog("Buddy", "Golden Retriever");
        dog.displayInfo();
        dog.bark();
        
        Cat cat = new Cat("Whiskers", "Persian");
        cat.displayInfo();
        cat.meow();
        
        System.out.println();
    }
    
    /**
     * Example 2: Method Overriding - Runtime Polymorphism
     */
    private static void example2_MethodOverriding() {
        System.out.println("Example 2: Method Overriding (Runtime Polymorphism)");
        System.out.println("---------------------------------------------------");
        
        Animal animal1 = new Dog("Max", "Labrador");
        Animal animal2 = new Cat("Fluffy", "Siamese");
        
        // Runtime polymorphism - method resolved at runtime
        animal1.makeSound(); // Calls Dog's makeSound()
        animal2.makeSound(); // Calls Cat's makeSound()
        
        System.out.println();
    }
    
    /**
     * Example 3: Method Overloading - Compile-time Polymorphism
     */
    private static void example3_MethodOverloading() {
        System.out.println("Example 3: Method Overloading (Compile-time Polymorphism)");
        System.out.println("----------------------------------------------------------");
        
        Calculator calc = new Calculator();
        
        System.out.println("calc.add(5, 3): " + calc.add(5, 3));
        System.out.println("calc.add(5.5, 3.2): " + calc.add(5.5, 3.2));
        System.out.println("calc.add(1, 2, 3): " + calc.add(1, 2, 3));
        System.out.println("calc.add(\"Hello\", \"World\"): " + calc.add("Hello", "World"));
        
        System.out.println();
    }
    
    /**
     * Example 4: Encapsulation - Data hiding with access modifiers
     */
    private static void example4_Encapsulation() {
        System.out.println("Example 4: Encapsulation");
        System.out.println("----------------------");
        
        BankAccount account = new BankAccount("123456", "John Doe");
        
        // Use public methods to access private fields
        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Account Holder: " + account.getAccountHolder());
        System.out.println("Balance: $" + account.getBalance());
        
        account.deposit(1000);
        System.out.println("After deposit: $" + account.getBalance());
        
        account.withdraw(300);
        System.out.println("After withdrawal: $" + account.getBalance());
        
        // Cannot directly access private fields
        // account.balance = 10000; // Compilation error!
        
        System.out.println();
    }
    
    /**
     * Example 5: Abstraction - Abstract classes and methods
     */
    private static void example5_Abstraction() {
        System.out.println("Example 5: Abstraction");
        System.out.println("---------------------");
        
        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(4, 6);
        
        System.out.println("Circle area: " + circle.calculateArea());
        System.out.println("Rectangle area: " + rectangle.calculateArea());
        
        circle.display();
        rectangle.display();
        
        System.out.println();
    }
    
    /**
     * Example 6: Constructor Chaining
     */
    private static void example6_ConstructorChaining() {
        System.out.println("Example 6: Constructor Chaining");
        System.out.println("-------------------------------");
        
        Student student1 = new Student();
        Student student2 = new Student("John");
        Student student3 = new Student("Jane", 20);
        
        System.out.println();
    }
    
    /**
     * Example 7: Super keyword
     */
    private static void example7_SuperKeyword() {
        System.out.println("Example 7: Super Keyword");
        System.out.println("-----------------------");
        
        Car car = new Car("Toyota", "Camry", 2023);
        car.displayInfo();
        
        System.out.println();
    }
    
    /**
     * Example 8: Interface vs Abstract Class
     */
    private static void example8_InterfaceVsAbstractClass() {
        System.out.println("Example 8: Interface vs Abstract Class");
        System.out.println("-------------------------------------");
        
        // Interface implementation
        Flyable bird = new Bird();
        bird.fly();
        
        // Abstract class implementation
        Vehicle vehicle = new CarVehicle("Toyota", "Camry");
        vehicle.start();
        vehicle.stop();
        
        System.out.println();
    }
    
    // ==================== Supporting Classes ====================
    
    /**
     * Parent class - Animal
     */
    static class Animal {
        protected String name;
        
        public Animal(String name) {
            this.name = name;
        }
        
        public void makeSound() {
            System.out.println(name + " makes a sound");
        }
        
        public void displayInfo() {
            System.out.println("Animal: " + name);
        }
    }
    
    /**
     * Child class - Dog (inherits from Animal)
     */
    static class Dog extends Animal {
        private String breed;
        
        public Dog(String name, String breed) {
            super(name); // Call parent constructor
            this.breed = breed;
        }
        
        @Override
        public void makeSound() {
            System.out.println(name + " barks: Woof! Woof!");
        }
        
        public void bark() {
            System.out.println(name + " is barking");
        }
        
        @Override
        public void displayInfo() {
            super.displayInfo(); // Call parent method
            System.out.println("Breed: " + breed);
        }
    }
    
    /**
     * Child class - Cat (inherits from Animal)
     */
    static class Cat extends Animal {
        private String breed;
        
        public Cat(String name, String breed) {
            super(name);
            this.breed = breed;
        }
        
        @Override
        public void makeSound() {
            System.out.println(name + " meows: Meow! Meow!");
        }
        
        public void meow() {
            System.out.println(name + " is meowing");
        }
        
        @Override
        public void displayInfo() {
            super.displayInfo();
            System.out.println("Breed: " + breed);
        }
    }
    
    /**
     * Method Overloading - Compile-time Polymorphism
     */
    static class Calculator {
        public int add(int a, int b) {
            return a + b;
        }
        
        public double add(double a, double b) {
            return a + b;
        }
        
        public int add(int a, int b, int c) {
            return a + b + c;
        }
        
        public String add(String a, String b) {
            return a + " " + b;
        }
    }
    
    /**
     * Encapsulation - BankAccount with private fields
     */
    static class BankAccount {
        private String accountNumber;
        private String accountHolder;
        private double balance;
        
        public BankAccount(String accountNumber, String accountHolder) {
            this.accountNumber = accountNumber;
            this.accountHolder = accountHolder;
            this.balance = 0.0;
        }
        
        // Public getters
        public String getAccountNumber() {
            return accountNumber;
        }
        
        public String getAccountHolder() {
            return accountHolder;
        }
        
        public double getBalance() {
            return balance;
        }
        
        // Public methods to modify balance
        public void deposit(double amount) {
            if (amount > 0) {
                balance += amount;
                System.out.println("Deposited: $" + amount);
            }
        }
        
        public void withdraw(double amount) {
            if (amount > 0 && amount <= balance) {
                balance -= amount;
                System.out.println("Withdrawn: $" + amount);
            } else {
                System.out.println("Insufficient balance!");
            }
        }
    }
    
    /**
     * Abstract class - Shape
     */
    abstract static class Shape {
        protected String name;
        
        public Shape(String name) {
            this.name = name;
        }
        
        // Abstract method - must be implemented by subclasses
        public abstract double calculateArea();
        
        // Concrete method
        public void display() {
            System.out.println(name + " area: " + calculateArea());
        }
    }
    
    /**
     * Concrete class - Circle
     */
    static class Circle extends Shape {
        private double radius;
        
        public Circle(double radius) {
            super("Circle");
            this.radius = radius;
        }
        
        @Override
        public double calculateArea() {
            return Math.PI * radius * radius;
        }
    }
    
    /**
     * Concrete class - Rectangle
     */
    static class Rectangle extends Shape {
        private double width;
        private double height;
        
        public Rectangle(double width, double height) {
            super("Rectangle");
            this.width = width;
            this.height = height;
        }
        
        @Override
        public double calculateArea() {
            return width * height;
        }
    }
    
    /**
     * Constructor Chaining - Student class
     */
    static class Student {
        private String name;
        private int age;
        
        public Student() {
            this("Unknown", 0);
            System.out.println("Default constructor called");
        }
        
        public Student(String name) {
            this(name, 0);
            System.out.println("Constructor with name called");
        }
        
        public Student(String name, int age) {
            this.name = name;
            this.age = age;
            System.out.println("Full constructor called - Name: " + name + ", Age: " + age);
        }
    }
    
    /**
     * Super keyword example - Vehicle hierarchy
     */
    static class VehicleBase {
        protected String brand;
        
        public VehicleBase(String brand) {
            this.brand = brand;
            System.out.println("Vehicle constructor called");
        }
        
        public void displayInfo() {
            System.out.println("Brand: " + brand);
        }
    }
    
    static class Car extends VehicleBase {
        private String model;
        private int year;
        
        public Car(String brand, String model, int year) {
            super(brand); // Call parent constructor
            this.model = model;
            this.year = year;
            System.out.println("Car constructor called");
        }
        
        @Override
        public void displayInfo() {
            super.displayInfo(); // Call parent method
            System.out.println("Model: " + model);
            System.out.println("Year: " + year);
        }
    }
    
    /**
     * Interface example
     */
    interface Flyable {
        void fly();
    }
    
    static class Bird implements Flyable {
        @Override
        public void fly() {
            System.out.println("Bird is flying");
        }
    }
    
    /**
     * Abstract class example
     */
    abstract static class AbstractVehicle {
        protected String brand;
        
        public AbstractVehicle(String brand) {
            this.brand = brand;
        }
        
        public abstract void start();
        
        public void stop() {
            System.out.println(brand + " stopped");
        }
    }
    
    static class CarVehicle extends AbstractVehicle {
        private String model;
        
        public CarVehicle(String brand, String model) {
            super(brand);
            this.model = model;
        }
        
        @Override
        public void start() {
            System.out.println(brand + " " + model + " started");
        }
    }
}

