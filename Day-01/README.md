# ☕ Day 01 – Java Fundamentals, Classes, Objects, Methods & Constructors

![Java](https://img.shields.io/badge/Java-Core%20Java-orange?style=for-the-badge&logo=openjdk)
![Day](https://img.shields.io/badge/Day-01-blue?style=for-the-badge)
![Level](https://img.shields.io/badge/Level-Beginner-green?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Completed-success?style=for-the-badge)

> Building a strong foundation in Core Java through conceptual learning, hands-on coding, practical examples and problem-solving.

---

## 📑 Table of Contents

1. [Introduction to Java](#01-introduction-to-java)
2. [Features of Java](#02-features-of-java)
3. [Applications of Java](#03-applications-of-java)
4. [Object-Oriented Programming](#04-object-oriented-programming)
5. [Four Pillars of OOP](#05-four-pillars-of-oop)
6. [JDK, JRE and JVM](#06-jdk-jre-and-jvm)
7. [Bytecode and Platform Independence](#07-bytecode-and-platform-independence)
8. [Java Program Structure and Syntax](#08-java-program-structure-and-syntax)
9. [Main Method](#09-main-method)
10. [Java Program Execution](#10-java-program-execution)
11. [Class and Object](#11-class-and-object)
12. [Object Creation](#12-object-creation)
13. [Methods in Java](#13-methods-in-java)
14. [Types of Methods](#14-types-of-methods)
15. [Static and Non-Static Methods](#15-static-and-non-static-methods)
16. [Methods vs Functions](#16-methods-vs-functions)
17. [Parameters and Arguments](#17-parameters-and-arguments)
18. [Return and Void](#18-return-and-void)
19. [Constructors](#19-constructors)
20. [Types of Constructors](#20-types-of-constructors)
21. [Constructor Overloading](#21-constructor-overloading)
22. [Copy Constructor](#22-copy-constructor)
23. [Constructor Chaining](#23-constructor-chaining)
24. [This Keyword](#24-this-keyword)
25. [Super Keyword](#25-super-keyword)
26. [This vs Super](#26-this-vs-super)
27. [Method vs Constructor](#27-method-vs-constructor)
28. [Types of Variables](#28-types-of-variables)
29. [Static Keyword](#29-static-keyword)
30. [Final Keyword](#30-final-keyword)
31. [Access Modifiers](#31-access-modifiers)
32. [Java Memory Management](#32-java-memory-management)
33. [Types of Errors](#33-types-of-errors)
34. [Complete Practical Program](#34-complete-practical-program)
35. [Compilation and Execution Commands](#35-compilation-and-execution-commands)
36. [Practice Programs](#36-practice-programs)
37. [Quick Revision](#37-quick-revision)
38. [Learning Checklist](#38-learning-checklist)

---

# 01. Introduction to Java

Java is a high-level, class-based, object-oriented programming language designed to be platform-independent.

Java was originally developed by James Gosling and his team at Sun Microsystems and released in 1995.

Java follows the principle of **WORA – Write Once, Run Anywhere.**

A Java program can be compiled into bytecode and executed on different operating systems using a compatible Java Virtual Machine.

### Basic Java Program

```java
public class HelloWorld {

    public static void main(String[] args) {

        System.out.println("Hello Java");
    }
}
```

### Output

```text
Hello Java
```

### Important Characteristics

- High-level programming language
- Object-oriented
- Platform-independent bytecode
- Strongly typed
- Automatic memory management
- Supports multithreading
- Rich standard library

---

# 02. Features of Java

| Feature | Explanation |
|---|---|
| Simple | Provides a structured programming syntax |
| Object-Oriented | Supports classes, objects and OOP principles |
| Platform Independent | Bytecode can run on compatible JVMs |
| Secure | Provides bytecode verification and access controls |
| Robust | Supports exception handling and memory management |
| Portable | Provides consistent primitive data type sizes |
| Multithreaded | Supports concurrent execution of multiple threads |
| Distributed | Provides networking and distributed computing APIs |
| High Performance | Uses techniques such as Just-In-Time compilation |
| Dynamic | Supports runtime class loading |
| Architecture Neutral | Bytecode is independent of a specific CPU architecture |
| Garbage Collection | Automatically manages unreachable objects |

---

# 03. Applications of Java

Java is widely used in different software development fields.

| Application | Technologies / Examples |
|---|---|
| Web Development | Spring Boot, JSP, Servlets |
| Backend Development | REST APIs, Microservices |
| Mobile Development | Android applications |
| Desktop Applications | Swing, JavaFX |
| Enterprise Applications | Banking, ERP, CRM |
| Cloud Computing | Cloud-based backend services |
| Big Data | Hadoop ecosystem |
| Database Applications | JDBC, Hibernate |
| Automation Testing | Selenium WebDriver |
| E-Commerce | Product, order and payment services |

---

# 04. Object-Oriented Programming

Object-Oriented Programming is a programming approach that organizes software around objects containing data and behavior.

### Important OOP Components

- Class
- Object
- Variables
- Methods
- Constructors
- Inheritance
- Encapsulation
- Polymorphism
- Abstraction

### Real-Life Example

Consider a car.

| Component | Example |
|---|---|
| Class | Car |
| Object | BMW, Audi, Tata |
| Properties | Color, Model, Price |
| Methods | start(), stop(), accelerate() |

### Example

```java
class Car {

    String brand = "BMW";
    String color = "Black";

    void start() {
        System.out.println("Car started");
    }

    public static void main(String[] args) {

        Car c1 = new Car();

        System.out.println(c1.brand);
        System.out.println(c1.color);

        c1.start();
    }
}
```

### Why Java is not purely object-oriented

Java supports primitive data types such as:

- int
- char
- float
- double
- boolean

Primitive values are not objects.

Java provides wrapper classes to represent primitive values as objects.

| Primitive Type | Wrapper Class |
|---|---|
| int | Integer |
| char | Character |
| double | Double |
| float | Float |
| boolean | Boolean |
| byte | Byte |
| short | Short |
| long | Long |

### Autoboxing and Unboxing

```java
class WrapperDemo {

    public static void main(String[] args) {

        int number = 100;

        Integer obj = number;

        int value = obj;

        System.out.println(obj);
        System.out.println(value);
    }
}
```

- Autoboxing converts a primitive value into its wrapper object.
- Unboxing converts a wrapper object into its primitive value.

---

# 05. Four Pillars of OOP

```mermaid
flowchart TD
    A[Object-Oriented Programming]
    A --> B[Encapsulation]
    A --> C[Inheritance]
    A --> D[Polymorphism]
    A --> E[Abstraction]
```

## 5.1 Encapsulation

Encapsulation is the process of combining data and methods within a class while controlling access to the data.

### Example

```java
class Employee {

    private int salary;

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public int getSalary() {
        return salary;
    }

    public static void main(String[] args) {

        Employee e1 = new Employee();

        e1.setSalary(50000);

        System.out.println(e1.getSalary());
    }
}
```

## 5.2 Inheritance

Inheritance allows a child class to acquire accessible properties and methods from a parent class.

```java
class Parent {

    void show() {
        System.out.println("Parent method");
    }
}

class Child extends Parent {

    public static void main(String[] args) {

        Child c1 = new Child();

        c1.show();
    }
}
```

## 5.3 Polymorphism

Polymorphism allows the same method name or interface to represent different behaviors.

### Types

- Compile-time Polymorphism – Method Overloading
- Runtime Polymorphism – Method Overriding

### Method Overloading Example

```java
class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {

        Calculator c = new Calculator();

        System.out.println(c.add(10, 20));
        System.out.println(c.add(10, 20, 30));
    }
}
```

## 5.4 Abstraction

Abstraction exposes essential behavior while hiding unnecessary implementation details.

Abstraction can be achieved using abstract classes and interfaces.

```java
abstract class Vehicle {

    abstract void start();
}

class Bike extends Vehicle {

    void start() {
        System.out.println("Bike started");
    }

    public static void main(String[] args) {

        Bike b = new Bike();

        b.start();
    }
}
```

---

# 06. JDK, JRE and JVM

## JDK – Java Development Kit

JDK provides the tools required to develop, compile, debug and execute Java applications.

### Components

- Java Compiler – javac
- Java Launcher – java
- Java Debugger – jdb
- Java Documentation Tool – javadoc
- Runtime components
- Standard libraries

## JRE – Java Runtime Environment

JRE refers to the runtime environment required to execute Java applications.

It includes the JVM and supporting libraries.

Modern Java installations commonly provide runtime components as part of the JDK or through custom runtime images.

## JVM – Java Virtual Machine

JVM is responsible for executing Java bytecode.

### Responsibilities

- Loading classes
- Verifying bytecode
- Executing bytecode
- Managing runtime memory
- Performing garbage collection
- Supporting JIT compilation

### Conceptual Architecture

```mermaid
flowchart TD
    A[JDK]
    A --> B[Development Tools]
    A --> C[Runtime Environment]
    B --> D[Java Compiler]
    B --> E[Debugger and Documentation Tools]
    C --> F[JVM]
    C --> G[Java Libraries]
    F --> H[Class Loader]
    F --> I[Execution Engine]
    F --> J[Runtime Memory]
```

### Difference Between JDK, JRE and JVM

| Feature | JDK | JRE | JVM |
|---|---|---|---|
| Full Form | Java Development Kit | Java Runtime Environment | Java Virtual Machine |
| Purpose | Develop Java applications | Provide runtime environment | Execute bytecode |
| Compiler | Yes | No | No |
| Development Tools | Yes | No | No |
| Runtime Libraries | Yes | Yes | Uses them |
| Platform-Specific Implementation | Yes | Yes | Yes |

---

# 07. Bytecode and Platform Independence

Bytecode is the intermediate instruction format generated by the Java compiler.

The Java compiler converts a `.java` source file into one or more `.class` files.

```mermaid
flowchart TD
    A[Java Source Code]
    A --> B[Java Compiler - javac]
    B --> C[Bytecode - class file]
    C --> D[Windows JVM]
    C --> E[Linux JVM]
    C --> F[macOS JVM]
    D --> G[Output]
    E --> G
    F --> G
```

### Important Points

- Java source code uses the `.java` extension.
- Java bytecode is stored in `.class` files.
- Bytecode is platform-independent.
- JVM implementations are platform-specific.
- A compatible JVM is required to execute the generated bytecode.

### Compilation

```bash
javac HelloWorld.java
```

### Execution

```bash
java HelloWorld
```

---

# 08. Java Program Structure and Syntax

```java
public class Demo {

    public static void main(String[] args) {

        System.out.println("Welcome to Java");
    }
}
```

| Keyword / Symbol | Purpose |
|---|---|
| public | Access modifier |
| class | Declares a class |
| Demo | Class name |
| static | Associates a member with the class |
| void | Indicates no return value |
| main | Traditional application entry method |
| String[] | Array of strings |
| args | Parameter name |
| System | Predefined Java class |
| out | Standard output stream |
| println() | Prints output followed by a new line |
| `{ }` | Defines a block |
| `;` | Terminates a statement |

### Basic Syntax Rules

- Java is case-sensitive.
- Keywords are generally written in lowercase.
- Statements such as assignments end with a semicolon.
- Class names conventionally use PascalCase.
- Method and variable names conventionally use camelCase.
- A public top-level class must match its source filename when using javac.
- A source file may contain multiple non-public top-level classes.

### Comments in Java

```java
// Single-line comment

/*
   Multi-line comment
*/

/**
 * Documentation comment
 */
```

---

# 09. Main Method

The main method is the conventional entry point of a standalone Java application.

```java
public static void main(String[] args)
{
    System.out.println("Program started");
}
```

## Understanding Each Keyword

### public

Allows the method to be accessed publicly.

### static

Allows the method to be invoked without creating an object of the class.

### void

Indicates that the method does not return a value.

### main

The conventional method name recognized by the Java launcher.

### String[] args

Stores command-line arguments passed during program execution.

### Command-Line Arguments Example

```java
class MainDemo {

    public static void main(String[] args) {

        if (args.length > 0) {
            System.out.println("Welcome " + args[0]);
        }
    }
}
```

```bash
javac MainDemo.java
java MainDemo Jayesh
```

### Output

```text
Welcome Jayesh
```

## Main Method Variations

The following table describes traditional Java 8-compatible application execution.

| Main Method | Compiles | Traditional Entry Point |
|---|---|---|
| `public static void main(String[] args)` | Yes | Yes |
| `static public void main(String[] args)` | Yes | Yes |
| `public static void main(String... args)` | Yes | Yes |
| `public void main(String[] args)` | Yes | No |
| `private static void main(String[] args)` | Yes | No |
| `static void main(String[] args)` | Yes | No |
| `public static void main()` | Yes | No |
| `public static int main(String[] args)` | Yes, with a valid return statement | No |

> Java 25 introduced finalized support for additional main method forms, including eligible instance main methods and no-argument main methods. This preparation series follows traditional Java syntax for compatibility.

## Can Java compile without a main method?

Yes.

```java
class Student {

    void display() {
        System.out.println("Student class");
    }
}
```

The class can be compiled successfully.

```bash
javac Student.java
```

However, this class does not provide an application entry point for direct execution.

---

# 10. Java Program Execution

### Example

```java
class ExecutionDemo {

    static void add() {

        int a = 10;
        int b = 20;

        System.out.println(a + b);
    }

    public static void main(String[] args) {

        System.out.println("Program started");

        add();

        System.out.println("Program ended");
    }
}
```

### Output

```text
Program started
30
Program ended
```

### Execution Flow

```mermaid
flowchart TD
    A[Write Java Source Code]
    A --> B[Compile using javac]
    B --> C[Generate Bytecode]
    C --> D[Load and Initialize Class]
    D --> E[Execute main method]
    E --> F[Print Program started]
    F --> G[Call add method]
    G --> H[Calculate and Print 30]
    H --> I[Return to main]
    I --> J[Print Program ended]
    J --> K[Program Ends]
```

---

# 11. Class and Object

## Class

A class is a blueprint or template used to create objects.

A class defines properties and behavior.

### Syntax

```java
class Student {

    String name;
    int age;

    void display() {
        System.out.println(name);
        System.out.println(age);
    }
}
```

## Object

An object is an instance of a class.

An object has:

- State
- Behavior
- Identity

### Example

```java
class Student {

    String name;
    int age;

    void display() {

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {

        Student s1 = new Student();

        s1.name = "Jayesh";
        s1.age = 24;

        s1.display();
    }
}
```

### Class and Object Representation

```mermaid
flowchart TD
    A[Student Class]
    A --> B[Object s1]
    A --> C[Object s2]
    B --> D["Name = Jayesh<br/>Age = 24"]
    C --> E["Name = Sairaj<br/>Age = 22"]
```

### Class vs Object

| Class | Object |
|---|---|
| Blueprint | Instance of a class |
| Defines properties | Stores instance-specific values |
| Defines behavior | Can perform behavior through methods |
| Declared using class keyword | Commonly created using new keyword |
| One class can define many objects | Each object has its own identity |

---

# 12. Object Creation

```java
Student s1 = new Student();
```

### Understanding Object Creation

| Component | Explanation |
|---|---|
| Student | Class name and reference type |
| s1 | Reference variable |
| `=` | Assignment operator |
| new | Creates a new object |
| Student() | Constructor invocation |

### Steps

1. Declare a reference variable.
2. Allocate memory for the new object.
3. Initialize fields with default values.
4. Execute initialization logic and constructor code.
5. Assign the resulting reference to the variable.

### Memory Representation

```mermaid
flowchart LR
    A["Local Reference<br/>s1"] --> B["Student Object<br/>name = Jayesh<br/>age = 24"]
```

### Multiple Object Creation

```java
Student s1 = new Student();
Student s2 = new Student();
Student s3 = new Student();
```

Each `new` expression creates a separate object.

---

# 13. Methods in Java

A method is a block of code defined inside a class that performs a specific task.

Methods improve code reusability, readability and maintainability.

### General Syntax

```java
returnType methodName(parameters)
{
    // Method body
}
```

### Example

```java
class MethodDemo {

    void greet() {

        System.out.println("Welcome to Java");
    }

    public static void main(String[] args) {

        MethodDemo obj = new MethodDemo();

        obj.greet();
    }
}
```

### Advantages of Methods

- Code reusability
- Reduced code duplication
- Modular programming
- Easier debugging
- Improved readability
- Easier maintenance

---

# 14. Types of Methods

Methods can be classified according to their origin, modifiers, parameters and return values.

## 14.1 Predefined Methods

Methods already provided by Java libraries.

```java
System.out.println("Hello");

Math.sqrt(25);

Math.max(10, 20);
```

## 14.2 User-Defined Methods

Methods created by the programmer.

```java
void greet() {

    System.out.println("Hello Jayesh");
}
```

## 14.3 Static Methods

Methods associated with the class.

```java
static void show() {

    System.out.println("Static method");
}
```

## 14.4 Instance Methods

Methods invoked using an object.

```java
void display() {

    System.out.println("Instance method");
}
```

## 14.5 Final Methods

Methods that cannot be overridden or hidden by subclasses.

```java
final void display() {

    System.out.println("Final method");
}
```

## 14.6 Abstract Methods

Methods declared without an implementation in an abstract class or interface.

```java
abstract class Shape {

    abstract void draw();
}
```

## 14.7 Methods Based on Parameters and Return Values

| Type | Example |
|---|---|
| No parameters, no return value | `void greet()` |
| Parameters, no return value | `void add(int a, int b)` |
| No parameters, returns a value | `int getNumber()` |
| Parameters, returns a value | `int multiply(int a, int b)` |

### Complete Program

```java
class MethodTypes {

    static void greet() {

        System.out.println("Hello Java");
    }

    static void add(int a, int b) {

        System.out.println(a + b);
    }

    static int getNumber() {

        return 100;
    }

    static int multiply(int a, int b) {

        return a * b;
    }

    public static void main(String[] args) {

        greet();

        add(10, 20);

        System.out.println(getNumber());

        System.out.println(multiply(5, 10));
    }
}
```

### Output

```text
Hello Java
30
100
50
```

---

# 15. Static and Non-Static Methods

## Static Method

A static method belongs to the class and can be called directly using the class name.

```java
class StaticMethod {

    static int quantity = 10;
    static int price = 230;

    static void display() {

        System.out.println("Quantity: " + quantity);
        System.out.println("Price: " + price);

        int total = quantity * price;

        System.out.println("Total: " + total);
    }

    public static void main(String[] args) {

        StaticMethod.display();
    }
}
```

### Output

```text
Quantity: 10
Price: 230
Total: 2300
```

## Non-Static Method

A non-static method belongs to an object and can access its instance variables.

```java
class InstanceMethod {

    String name = "Jayesh";

    void display() {

        System.out.println("Name: " + name);
    }

    public static void main(String[] args) {

        InstanceMethod obj = new InstanceMethod();

        obj.display();
    }
}
```

### Difference

| Static Method | Non-Static Method |
|---|---|
| Belongs to the class | Associated with an object |
| Declared using static | Declared without static |
| Can be called without an object | Requires an object |
| Cannot directly access instance fields | Can directly access instance fields |
| Cannot use this | Can use this |
| Supports method hiding | Supports method overriding when eligible |
| `ClassName.method()` | `object.method()` |

### Accessing an Instance Variable Inside a Static Method

```java
class Demo {

    int number = 100;

    static void show() {

        Demo obj = new Demo();

        System.out.println(obj.number);
    }

    public static void main(String[] args) {

        Demo.show();
    }
}
```

---

# 16. Methods vs Functions

A function is a reusable block of code that performs a particular task.

In Java, functions declared as members of classes or interfaces are called methods.

| Function | Method |
|---|---|
| General programming concept | Function associated with a class or interface |
| Can exist independently in some languages | Declared within a Java type |
| Common in C and other languages | Common in Java |
| May be called directly | Called through a class, object or current scope |

### Example

```java
class FunctionDemo {

    static int addition(int a, int b) {

        return a + b;
    }

    public static void main(String[] args) {

        System.out.println(addition(10, 20));
    }
}
```

---

# 17. Parameters and Arguments

## Parameters

Parameters are variables declared in a method or constructor definition to receive values.

## Arguments

Arguments are actual values or expressions passed during a method or constructor call.

```java
class ParameterDemo {

    static void add(int a, int b) {

        System.out.println(a + b);
    }

    public static void main(String[] args) {

        add(10, 20);
    }
}
```

### Representation

```mermaid
flowchart TD
    A["Method Call<br/>add(10, 20)"]
    A --> B["Parameter a receives 10"]
    A --> C["Parameter b receives 20"]
    B --> D["a + b"]
    C --> D
    D --> E["Output = 30"]
```

| Parameters | Arguments |
|---|---|
| Declared in method definition | Passed during method calling |
| Receive values | Provide values |
| Formal parameters | Actual arguments |
| `int a, int b` | `10, 20` |

### Important Point

Java always uses pass-by-value.

For objects, the value copied into the parameter is an object reference.

---

# 18. Return and Void

## void

The void keyword indicates that a method does not return a value to its caller.

```java
class VoidDemo {

    static void add(int a, int b) {

        System.out.println(a + b);
    }

    public static void main(String[] args) {

        add(10, 20);
    }
}
```

## return

The return statement transfers control back to the caller and can provide a result.

```java
class ReturnDemo {

    static int add(int a, int b) {

        return a + b;
    }

    public static void main(String[] args) {

        int result = add(10, 20);

        System.out.println(result);
    }
}
```

### Difference

| void Method | Value-Returning Method |
|---|---|
| Does not return a value | Returns a value |
| Can perform actions directly | Provides a result to the caller |
| Example `void add()` | Example `int add()` |
| Result cannot be assigned | Result can be assigned |
| Can use `return;` | Uses `return value;` |

---

# 19. Constructors

A constructor is a special class member used to initialize an object during its creation.

### Rules of Constructors

- Constructor name must match the class name.
- Constructors do not have a return type.
- Constructors execute during object creation.
- Constructors can accept parameters.
- Constructors can be overloaded.
- Constructors are not inherited.
- Constructors cannot be static, final or abstract.
- Constructors can have access modifiers.

### Example

```java
class ConstructorDemo {

    ConstructorDemo() {

        System.out.println("Constructor called");
    }

    public static void main(String[] args) {

        ConstructorDemo obj = new ConstructorDemo();
    }
}
```

### Output

```text
Constructor called
```

### Constructor Execution

```mermaid
flowchart TD
    A[Main Method]
    A --> B[Create Object]
    B --> C[Allocate Memory]
    C --> D[Initialize Object]
    D --> E[Execute Constructor]
    E --> F[Object Ready]
```

---

# 20. Types of Constructors

```mermaid
flowchart TD
    A[Constructors]
    A --> B[Compiler-Provided Default Constructor]
    A --> C[User-Defined No-Argument Constructor]
    A --> D[Parameterized Constructor]
    D --> E[Copy Constructor Pattern]
```

## 20.1 Default Constructor

If a class does not declare any constructor, the Java compiler provides a default constructor.

```java
class DefaultConstructor {

    int age;
    String name;

    public static void main(String[] args) {

        DefaultConstructor obj = new DefaultConstructor();

        System.out.println(obj.age);
        System.out.println(obj.name);
    }
}
```

### Output

```text
0
null
```

The values are produced by Java's default initialization of instance variables.

## 20.2 No-Argument Constructor

A constructor explicitly written without parameters.

```java
class NoArgument {

    NoArgument() {

        System.out.println("No-argument constructor called");
    }

    public static void main(String[] args) {

        NoArgument obj = new NoArgument();
    }
}
```

## 20.3 Parameterized Constructor

A constructor that accepts parameters to initialize an object.

```java
class Parameterized {

    String name;
    int age;

    Parameterized(String name, int age) {

        this.name = name;
        this.age = age;
    }

    void display() {

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {

        Parameterized p1 = new Parameterized("Jayesh", 24);

        p1.display();
    }
}
```

## 20.4 Copy Constructor

A user-defined constructor that creates a new object using an existing object's data.

```java
Student(Student obj)
{
    this.name = obj.name;
    this.age = obj.age;
}
```

Java does not automatically generate a copy constructor.

---

# 21. Constructor Overloading

Constructor overloading means defining multiple constructors in the same class with different parameter lists.

Constructors can differ in:

- Number of parameters
- Types of parameters
- Order of different parameter types

### Example

```java
class ConstructorOverloading {

    ConstructorOverloading() {

        System.out.println("No-argument constructor");
    }

    ConstructorOverloading(String name) {

        System.out.println("Name: " + name);
    }

    ConstructorOverloading(String name, int age) {

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {

        ConstructorOverloading c1 =
                new ConstructorOverloading();

        ConstructorOverloading c2 =
                new ConstructorOverloading("Jayesh");

        ConstructorOverloading c3 =
                new ConstructorOverloading("Jayesh", 24);
    }
}
```

### Output

```text
No-argument constructor
Name: Jayesh
Name: Jayesh
Age: 24
```

---

# 22. Copy Constructor

A copy constructor accepts an object of the same class and initializes a new object using its data.

### Complete Program

```java
class copyC {

    String name;
    int age;
    int salary;

    copyC(String name, int age, int salary) {

        this.name = name;
        this.age = age;
        this.salary = salary;

        System.out.println("Parameterized constructor called");
    }

    copyC(copyC obj) {

        this.name = obj.name;
        this.age = obj.age;
        this.salary = obj.salary;

        System.out.println("Copy constructor called");
    }

    void display() {

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
    }

    public static void main(String[] args) {

        copyC c1 = new copyC("Jayesh", 23, 50000);
        c1.display();

        copyC c2 = new copyC(c1);
        c2.display();
    }
}
```

### Output

```text
Parameterized constructor called
Name: Jayesh
Age: 23
Salary: 50000
Copy constructor called
Name: Jayesh
Age: 23
Salary: 50000
```

### Execution Flow

```mermaid
flowchart TD
    A["Create original object c1"]
    A --> B["Parameterized Constructor"]
    B --> C["c1<br/>Jayesh, 23, 50000"]
    C --> D["new copyC(c1)"]
    D --> E["Copy Constructor"]
    E --> F["c2<br/>Jayesh, 23, 50000"]
```

### Understanding Copy Constructor Assignment

| Expression | Meaning |
|---|---|
| `obj` | Reference to the original object |
| `this` | Reference to the new object |
| `obj.name` | Original object's name |
| `this.name` | New object's name |
| `this.name = obj.name` | Copies the name field value |

## Reference Assignment vs Copy Constructor

### Reference Assignment

```java
copyC c2 = c1;
```

```mermaid
flowchart LR
    A[c1] --> C[Same Object]
    B[c2] --> C
```

### Copy Constructor

```java
copyC c2 = new copyC(c1);
```

```mermaid
flowchart LR
    A[c1] --> B[Original Object]
    C[c2] --> D[New Object]
```

| Feature | Reference Assignment | Copy Constructor |
|---|---|---|
| Creates a new object | No | Yes |
| Number of objects | 1 | 2 |
| Same object identity | Yes | No |
| `c1 == c2` | true | false |
| Independent primitive fields | No | Yes |

### Shallow Copy and Deep Copy

- Shallow copy copies field values, including references to nested objects.
- Deep copy creates independent copies of relevant mutable nested objects.

---

# 23. Constructor Chaining

Constructor chaining is the process of calling one constructor from another constructor.

### Types

- `this()` – Calls another constructor of the same class.
- `super()` – Calls a constructor of the immediate parent class.

## Constructor Chaining Using this()

```java
class ConstructorChain {

    ConstructorChain() {

        this("Jayesh");

        System.out.println("No-argument constructor");
    }

    ConstructorChain(String name) {

        this(name, 24);

        System.out.println("Single parameter constructor");
    }

    ConstructorChain(String name, int age) {

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {

        ConstructorChain obj = new ConstructorChain();
    }
}
```

### Output

```text
Name: Jayesh
Age: 24
Single parameter constructor
No-argument constructor
```

### Execution Flow

```mermaid
flowchart TD
    A["new ConstructorChain()"]
    A --> B["No-argument constructor"]
    B --> C["this('Jayesh')"]
    C --> D["Single parameter constructor"]
    D --> E["this('Jayesh', 24)"]
    E --> F["Two parameter constructor"]
    F --> G["Return to single parameter constructor"]
    G --> H["Return to no-argument constructor"]
```

### Important Rules for Traditional Java Syntax

- Write `this()` or `super()` as the first statement in a constructor.
- A constructor cannot contain both explicit `this()` and `super()` invocations.
- Recursive constructor invocation is not allowed.
- Constructor chaining initializes one object through multiple constructor calls.

---

# 24. This Keyword

The `this` keyword refers to the current object of a class.

## Uses of this Keyword

| Use | Syntax |
|---|---|
| Access current object's variable | `this.name` |
| Call current object's method | `this.display()` |
| Call another constructor | `this()` |
| Pass current object as an argument | `method(this)` |
| Return current object | `return this;` |

## Example

```java
class ThisDemo {

    String name;
    int age;

    ThisDemo(String name, int age) {

        this.name = name;
        this.age = age;
    }

    void display() {

        System.out.println(this.name);
        System.out.println(this.age);
    }

    public static void main(String[] args) {

        ThisDemo obj = new ThisDemo("Jayesh", 24);

        obj.display();
    }
}
```

### Understanding this.name = name

```java
this.name = name;
```

| Left Side | Right Side |
|---|---|
| `this.name` | `name` |
| Instance variable | Constructor parameter |
| Belongs to the current object | Receives the supplied argument |

### Without this Keyword

```java
class Employee {

    String name;

    Employee(String employeeName) {

        name = employeeName;
    }
}
```

Using different parameter names avoids ambiguity.

### Common Mistake

```java
name = name;
```

When the parameter and instance variable have the same name, this statement assigns the parameter to itself.

Correct implementation:

```java
this.name = name;
```

---

# 25. Super Keyword

The `super` keyword is used to access members and constructors of the immediate parent class.

### Uses

- Access a parent class variable.
- Call a parent class method.
- Call a parent class constructor.

### Example

```java
class Parent {

    String name = "Parent";

    Parent() {

        System.out.println("Parent constructor");
    }

    void display() {

        System.out.println("Parent method");
    }
}

class Child extends Parent {

    String name = "Child";

    Child() {

        super();

        System.out.println("Child constructor");
    }

    void show() {

        System.out.println(super.name);
        System.out.println(this.name);

        super.display();
    }

    public static void main(String[] args) {

        Child obj = new Child();

        obj.show();
    }
}
```

### Output

```text
Parent constructor
Child constructor
Parent
Child
Parent method
```

### Parent and Child Constructor Execution

```mermaid
flowchart TD
    A[Create Child Object]
    A --> B[Invoke Child Constructor]
    B --> C[Invoke Parent Constructor]
    C --> D[Execute Parent Constructor Body]
    D --> E[Execute Child Constructor Body]
    E --> F[Object Initialization Complete]
```

---

# 26. This vs Super

| this | super |
|---|---|
| Refers to the current object | Accesses the immediate parent class implementation |
| Accesses current class fields | Accesses parent class fields |
| Calls current object's methods | Calls parent class methods |
| `this()` calls another constructor in the same class | `super()` calls a parent class constructor |
| `this.name` | `super.name` |
| Cannot be used in a static context | Cannot be used in a static context |

---

# 27. Method vs Constructor

| Method | Constructor |
|---|---|
| Performs a specific operation | Initializes an object |
| Can have any valid method name | Must match the class name |
| Has a declared return type or void | Has no return type |
| Called explicitly or by other code | Invoked during object initialization |
| Can be static | Cannot be static |
| Can be final | Cannot be final |
| Can be inherited when eligible | Cannot be inherited |
| Can be overridden when eligible | Cannot be overridden |
| Can be overloaded | Can be overloaded |
| Can execute multiple times on one object | Participates in the object's initialization |

---

# 28. Types of Variables

Java variables can be classified into three commonly studied categories.

```mermaid
flowchart TD
    A[Variables]
    A --> B[Local Variables]
    A --> C[Instance Variables]
    A --> D[Static Variables]
```

## 28.1 Local Variable

A variable declared inside a method, constructor or block.

```java
void display() {

    int bonus = 5000;

    System.out.println(bonus);
}
```

## 28.2 Instance Variable

A non-static field declared inside a class.

Every object has its own copy of the field.

```java
class Employee {

    String name;
    int salary;
}
```

## 28.3 Static Variable

A variable declared using the static keyword.

A static field is shared by instances of the same loaded class.

```java
static String company = "Deloitte";
```

### Complete Example

```java
class VariableDemo {

    static String company = "Deloitte";

    String employeeName;
    int employeeId;

    VariableDemo(String employeeName, int employeeId) {

        this.employeeName = employeeName;
        this.employeeId = employeeId;
    }

    void display() {

        int bonus = 10000;

        System.out.println("Company: " + company);
        System.out.println("Name: " + employeeName);
        System.out.println("ID: " + employeeId);
        System.out.println("Bonus: " + bonus);
    }

    public static void main(String[] args) {

        VariableDemo e1 = new VariableDemo("Jayesh", 101);
        VariableDemo e2 = new VariableDemo("Sairaj", 102);

        e1.display();
        e2.display();
    }
}
```

### Comparison

| Feature | Local Variable | Instance Variable | Static Variable |
|---|---|---|---|
| Declaration | Inside method or block | Inside class | Inside class with static |
| Belongs to | Execution scope | Object | Class |
| Default value | No | Yes | Yes |
| Shared between objects | No | No | Yes |
| Access using this | No | Yes | Class name preferred |
| Lifetime | Relevant execution | Object lifetime | Loaded class lifetime |

---

# 29. Static Keyword

The static keyword associates a member with the class instead of an individual object.

### Uses of static

- Static variables
- Static methods
- Static initialization blocks
- Static nested classes

### Complete Example

```java
class StaticDemo {

    static String company = "ABC Pvt Ltd";

    static {

        System.out.println("Static block executed");
    }

    static void show() {

        System.out.println("Company: " + company);
    }

    public static void main(String[] args) {

        StaticDemo.show();
    }
}
```

### Output

```text
Static block executed
Company: ABC Pvt Ltd
```

### Important Points

- Static members can be accessed using the class name.
- A static method cannot directly access instance variables.
- Static methods cannot use `this` or `super`.
- Static initialization blocks execute during class initialization.
- A top-level class cannot be declared static.
- A nested class can be declared static.

---

# 30. Final Keyword

The final keyword restricts reassignment, overriding or inheritance depending on where it is used.

## 30.1 Final Variable

A final variable can be assigned only once.

```java
final int salary = 10000;
```

The following statement produces a compilation error.

```java
salary = 20000;
```

## 30.2 Final Method

A final method cannot be overridden by a subclass.

```java
class Parent {

    final void display() {

        System.out.println("Final method");
    }
}
```

A final method can be called multiple times.

## 30.3 Final Class

A final class cannot be extended.

```java
final class Employee {

    void display() {

        System.out.println("Employee details");
    }
}
```

### Summary

| Declaration | Restriction |
|---|---|
| Final Variable | Cannot be reassigned |
| Final Method | Cannot be overridden |
| Final Class | Cannot be inherited |

### Final Reference

A final reference cannot be reassigned to another object, but the object's mutable fields may still change.

---

# 31. Access Modifiers

Access modifiers control the visibility of classes, constructors, methods and variables.

### Types

- public
- private
- protected
- default or package-private

| Access Modifier | Same Class | Same Package | Different Package Subclass | Different Package Non-Subclass |
|---|---|---|---|---|
| public | Yes | Yes | Yes | Yes |
| protected | Yes | Yes | Yes, with restrictions | No |
| default | Yes | Yes | No | No |
| private | Yes | No | No | No |

### Example

```java
class AccessDemo {

    public int a = 10;
    private int b = 20;
    protected int c = 30;
    int d = 40;

    void display() {

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
    }

    public static void main(String[] args) {

        AccessDemo obj = new AccessDemo();

        obj.display();
    }
}
```

---

# 32. Java Memory Management

Java manages memory automatically using the JVM.

## Main Runtime Memory Areas

| Memory Area | Purpose |
|---|---|
| Heap | Stores objects and arrays |
| JVM Stack | Stores method frames and local variables |
| Method Area | Stores class-level runtime information |
| PC Register | Tracks the current JVM instruction for a thread |
| Native Method Stack | Supports native method execution |

### JVM Memory Representation

```mermaid
flowchart TD
    A[JVM Runtime Memory]
    A --> B[Heap]
    A --> C[JVM Stack]
    A --> D[Method Area]
    A --> E[PC Register]
    A --> F[Native Method Stack]
    B --> G[Objects and Arrays]
    C --> H[Method Frames and Local Variables]
    D --> I[Class Metadata and Method Information]
```

## Stack and Heap Example

```java
class MemoryDemo {

    int age = 24;

    public static void main(String[] args) {

        int number = 100;

        MemoryDemo obj = new MemoryDemo();

        System.out.println(number);
        System.out.println(obj.age);
    }
}
```

### Conceptual Memory Layout

```mermaid
flowchart LR
    A["main() Stack Frame<br/>number = 100<br/>obj = reference"]
    A --> B["Heap Object<br/>age = 24"]
```

### Stack vs Heap

| Stack | Heap |
|---|---|
| Stores method execution frames | Stores objects and arrays |
| Each thread has its own JVM stack | Shared among threads |
| Frames are removed when methods finish | Unreachable objects may be garbage collected |
| Excessive recursion can cause StackOverflowError | Insufficient heap can cause OutOfMemoryError |

## Garbage Collection

Garbage collection automatically reclaims memory occupied by unreachable objects.

```java
class GarbageDemo {

    public static void main(String[] args) {

        GarbageDemo obj = new GarbageDemo();

        obj = null;
    }
}
```

If no other reachable reference exists, the object becomes eligible for garbage collection.

Garbage collection is not guaranteed to happen immediately.

---

# 33. Types of Errors

```mermaid
flowchart TD
    A[Programming Errors]
    A --> B[Compile-Time Errors]
    A --> C[Runtime Errors]
    A --> D[Logical Errors]
```

## 33.1 Compile-Time Error

An error detected by the compiler before successful execution.

### Example

```java
class CompileError {

    public static void main(String[] args) {

        int number = 100

        System.out.println(number);
    }
}
```

### Reason

Missing semicolon after `100`.

### Common Compile-Time Errors

- Missing semicolon
- Missing curly brackets
- Incorrect variable names
- Undeclared variables
- Incompatible data types
- Incorrect constructor arguments
- Incorrect method arguments
- Accessing instance variables directly from a static context

## 33.2 Runtime Error

An error or exception that occurs while the program is executing.

```java
class RuntimeError {

    public static void main(String[] args) {

        int a = 10;
        int b = 0;

        System.out.println(a / b);
    }
}
```

### Output

```text
java.lang.ArithmeticException: / by zero
```

### Common Runtime Exceptions

- ArithmeticException
- NullPointerException
- ArrayIndexOutOfBoundsException
- NumberFormatException
- ClassCastException

## 33.3 Logical Error

A logical error occurs when a program executes successfully but produces an incorrect result.

```java
class LogicalError {

    public static void main(String[] args) {

        int a = 10;
        int b = 20;

        int sum = a - b;

        System.out.println(sum);
    }
}
```

### Output

```text
-10
```

### Expected Output

```text
30
```

### Corrected Logic

```java
int sum = a + b;
```

### Comparison

| Compile-Time Error | Runtime Error | Logical Error |
|---|---|---|
| Detected during compilation | Occurs during execution | Produces incorrect behavior |
| Prevents successful compilation | May interrupt execution | Program may complete normally |
| Missing semicolon | Integer division by zero | Incorrect calculation |

---

# 34. Complete Practical Program

## Employee Management Using Core Java Concepts

This program combines the major concepts covered during Day 01.

### Concepts Used

- Class
- Object
- Static variable
- Instance variables
- Local variables
- Parameterized constructor
- Copy constructor
- Constructor overloading
- Constructor chaining
- this keyword
- Instance method
- Static method
- Final variable
- Final method
- Parameters and arguments
- Return type
- Object creation
- Method calling

```java
public class Employee {

    static String company = "Deloitte";

    String name;
    int employeeId;
    int salary;

    Employee(String name, int employeeId, int salary) {

        this.name = name;
        this.employeeId = employeeId;
        this.salary = salary;
    }

    Employee(Employee obj) {

        this(obj.name, obj.employeeId, obj.salary);
    }

    static void companyDetails() {

        System.out.println("Company: " + company);
    }

    int calculateSalary() {

        final int bonus = 10000;

        return salary + bonus;
    }

    final void display() {

        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Salary: " + salary);
        System.out.println("Total Salary: " + calculateSalary());

        System.out.println("-------------------------");
    }

    public static void main(String[] args) {

        Employee.companyDetails();

        Employee e1 = new Employee("Jayesh", 101, 50000);

        Employee e2 = new Employee("Sairaj", 102, 45000);

        Employee e3 = new Employee(e1);

        e3.name = "Rushikesh";
        e3.employeeId = 103;

        e1.display();
        e2.display();
        e3.display();
    }
}
```

### Output

```text
Company: Deloitte
Employee Name: Jayesh
Employee ID: 101
Salary: 50000
Total Salary: 60000
-------------------------
Employee Name: Sairaj
Employee ID: 102
Salary: 45000
Total Salary: 55000
-------------------------
Employee Name: Rushikesh
Employee ID: 103
Salary: 50000
Total Salary: 60000
-------------------------
```

---

# 35. Compilation and Execution Commands

## Check Java Installation

```powershell
java -version
```

## Check Java Compiler

```powershell
javac -version
```

## Check Current Directory

```powershell
Get-Location
```

## List Files and Folders

```powershell
Get-ChildItem
```

## Enter Day-01 Folder

```powershell
Set-Location .\Day-01
```

## Move Back One Directory

```powershell
Set-Location ..
```

## Switch from Day-02 to Day-01

```powershell
Set-Location ..\Day-01
```

## Compile Java Program

```powershell
javac Employee.java
```

## Execute Java Program

```powershell
java Employee
```

## Compile and Execute Multiple Examples

```powershell
javac this1.java
java this1
```

```powershell
javac copyC.java
java copyC
```

### Important Terminal Rules

- Save the Java file before execution.
- Verify the current working directory.
- Verify the filename and class name.
- Use the `.java` extension during compilation.
- Use the compiled class name during traditional execution.
- Remember that Java identifiers are case-sensitive.

---

# 36. Practice Programs

## Basic Level

- [ ] Print Hello World.
- [ ] Print personal information.
- [ ] Perform addition using a static method.
- [ ] Create a class and object.
- [ ] Create multiple objects of the same class.
- [ ] Access instance variables using an object.
- [ ] Access static variables using a class name.
- [ ] Create and call an instance method.
- [ ] Create a method with parameters.
- [ ] Create a method with a return value.

## Intermediate Level

- [ ] Create a Student Information System.
- [ ] Create an Employee Information System.
- [ ] Calculate salary and bonus.
- [ ] Calculate product quantity and total price.
- [ ] Implement a no-argument constructor.
- [ ] Implement a parameterized constructor.
- [ ] Implement constructor overloading.
- [ ] Implement method overloading.
- [ ] Demonstrate the this keyword.
- [ ] Demonstrate static and instance variables together.

## Advanced Foundation Level

- [ ] Implement a copy constructor.
- [ ] Compare copied objects and reference assignments.
- [ ] Implement constructor chaining using this().
- [ ] Implement constructor chaining using super().
- [ ] Demonstrate parent and child constructor execution.
- [ ] Create a program using final variables and final methods.
- [ ] Demonstrate local variable scope.
- [ ] Create a bank account management program.
- [ ] Create an employee salary management program.
- [ ] Combine all Day 01 concepts into a single Java program.

---

# 37. Quick Revision

| Concept | One-Line Revision |
|---|---|
| Java | High-level, class-based programming language |
| JDK | Provides Java development tools |
| JRE | Provides the Java runtime environment |
| JVM | Executes Java bytecode |
| Bytecode | Intermediate instructions generated by javac |
| Class | Blueprint for creating objects |
| Object | Instance of a class |
| Method | Reusable block of behavior |
| Constructor | Initializes an object |
| Default Constructor | Provided by compiler when no constructor is declared |
| No-Argument Constructor | Constructor without parameters |
| Parameterized Constructor | Constructor accepting arguments |
| Copy Constructor | Initializes an object from an existing object |
| Constructor Overloading | Multiple constructors with different parameter lists |
| Constructor Chaining | Calling one constructor from another |
| this | Refers to the current object |
| this() | Calls another constructor in the same class |
| super | Accesses parent class implementation |
| super() | Calls a parent class constructor |
| static | Associates a member with the class |
| final | Restricts reassignment, overriding or inheritance |
| void | Indicates no return value |
| return | Transfers control and optionally a result |
| Parameter | Variable receiving an argument |
| Argument | Value supplied during a call |
| Local Variable | Variable declared inside an execution scope |
| Instance Variable | Separate field for each object |
| Static Variable | Shared class-level field |
| Encapsulation | Combines data and behavior with controlled access |
| Inheritance | Acquires behavior from a parent class |
| Polymorphism | Supports different forms of behavior |
| Abstraction | Exposes essential behavior |
| Heap | Runtime storage for objects and arrays |
| Stack | Stores method execution frames |
| Garbage Collection | Reclaims unreachable objects |
| Compile-Time Error | Error detected during compilation |
| Runtime Error | Failure during execution |
| Logical Error | Incorrect program behavior or result |

---

# 38. Learning Checklist

## Java Fundamentals

- [x] Introduction to Java
- [x] Features of Java
- [x] Applications of Java
- [x] Platform independence
- [x] JDK, JRE and JVM
- [x] Bytecode
- [x] Java program structure
- [x] Java syntax
- [x] Main method
- [x] Java compilation and execution

## Object-Oriented Programming Fundamentals

- [x] Introduction to OOP
- [x] Four pillars of OOP – Overview
- [x] Class and object
- [x] Object creation
- [x] Object reference variables
- [x] Multiple object creation

## Methods

- [x] Introduction to methods
- [x] Types of methods
- [x] Static methods
- [x] Instance methods
- [x] Methods vs functions
- [x] Parameters and arguments
- [x] Return and void
- [x] Method calling
- [x] Method overloading – Introduction

## Constructors

- [x] Introduction to constructors
- [x] Default constructor
- [x] No-argument constructor
- [x] Parameterized constructor
- [x] Copy constructor
- [x] Constructor overloading
- [x] Constructor chaining
- [x] Constructor vs method
- [x] Parent and child constructor execution

## Keywords and Variables

- [x] this keyword
- [x] super keyword
- [x] this vs super
- [x] static keyword
- [x] final keyword
- [x] Local variables
- [x] Instance variables
- [x] Static variables
- [x] Access modifiers – Introduction

## Memory and Error Handling Fundamentals

- [x] Java program execution flow
- [x] Stack and heap memory
- [x] Garbage collection – Introduction
- [x] Compile-time errors
- [x] Runtime errors
- [x] Logical errors
- [x] Debugging common Java syntax mistakes

---

# 🎯 Day 01 Learning Outcomes

After completing Day 01, I developed a foundational understanding of:

- How Java programs are compiled and executed.
- How the JDK, JRE and JVM work together.
- How to create classes and objects.
- How to declare and call different types of methods.
- How parameters and arguments work.
- How constructors initialize objects.
- How to implement constructor overloading and copy constructors.
- How to use this, super, static and final keywords.
- How local, instance and static variables behave.
- How objects and method calls are managed during execution.
- How to identify and fix common Java programming errors.

---

# 🚀 Next Topic – Day 02

- Variables
- Java Keywords
- Java Tokens
- Identifiers
- Literals
- Primitive Data Types
- Non-Primitive Data Types
- Type Casting
- Arithmetic Operators
- Relational Operators
- Logical Operators
- Assignment Operators
- Unary Operators
- Bitwise Operators
- Ternary Operator
- Operator Precedence
- Topic-Based Coding Practice

---

# 👨‍💻 Author

**Jayesh Gujar**

Final-Year Computer Science Engineering Student  
Java Full Stack Developer | Software Engineering Aspirant

- [GitHub](https://github.com/JayeshGujar327)
- [LinkedIn](https://www.linkedin.com/in/jayesh-gujar-943626315/)
- [Portfolio](https://thejayeshport1.netlify.app/)
- [LeetCode](https://leetcode.com/u/Jayesh327/)
- [Java Preparation Series](https://github.com/JayeshGujar327/java-preparation-series-)

---

## 📌 Preparation Strategy

**Learn → Understand → Implement → Debug → Practice → Revise**

> Consistent coding practice turns theoretical knowledge into practical programming skills.

---

⭐ Day 01 Completed | Core Java Preparation Series