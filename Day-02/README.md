# Day-02 Java Preparation

<!-- ========================================================= -->
<!--          JAVA PREPARATION SERIES - DAY 02                -->
<!--              Author: Jayesh Gujar                        -->
<!-- ========================================================= -->

# ☕ Day 02 — Java Fundamentals and Programming Concepts

![Java](https://img.shields.io/badge/Java-27-orange)
![Status](https://img.shields.io/badge/Theory-Completed-success)
![Practice](https://img.shields.io/badge/Coding-Practice-blue)
![IDE](https://img.shields.io/badge/IDE-VS%20Code-blue)

## 📌 Overview

On Day 02 of my Java Preparation Series, I studied the fundamental
building blocks of Java programming, including keywords, tokens,
variables, data types, operators and input/output operations.

The objective of this session was to strengthen my core Java
knowledge, improve logical thinking and apply theoretical concepts
through practical coding and interview preparation.

---

<!-- ================= TABLE OF CONTENTS ================= -->

## 📚 Topics Covered

| No. | Topic | Status |
|-----|-------|--------|
| 01 | Keywords in Java | ✅ Covered |
| 02 | Reserved and Contextual Keywords | ✅ Covered |
| 03 | this Keyword | ✅ Covered |
| 04 | super Keyword | ✅ Covered |
| 05 | static Keyword | ✅ Covered |
| 06 | final Keyword | ✅ Covered |
| 07 | final vs finally vs finalize | ✅ Covered |
| 08 | Tokens | ✅ Covered |
| 09 | Identifiers | ✅ Covered |
| 10 | Literals | ✅ Covered |
| 11 | Variables | ✅ Covered |
| 12 | Types of Variables | ✅ Covered |
| 13 | Variable Scope and Lifetime | ✅ Covered |
| 14 | Variable Shadowing | ✅ Covered |
| 15 | var and Type Inference | ✅ Covered |
| 16 | Access Modifiers | ✅ Covered |
| 17 | Primitive and Reference Data Types | ✅ Covered |
| 18 | Type Casting and Type Promotion | ✅ Covered |
| 19 | Operators | ✅ Covered |
| 20 | Operator Precedence and Associativity | ✅ Covered |
| 21 | Scanner Class | ✅ Covered |
| 22 | Input and Output Operations | ✅ Covered |
| 23 | Modern Java 27 Features | ✅ Covered |
| 24 | Coding and Interview Practice | 🚀 In Progress |

---

<!-- ================= KEYWORDS ================= -->

# 01. Keywords in Java

## Definition

Keywords are predefined words in Java that have a specific
meaning and are used to define the syntax, structure and
functionality of a program.

Reserved keywords cannot be used as ordinary identifiers.

### Types of Keywords

- Reserved Keywords
- Contextual Keywords

### Examples

```java
int age = 21;

final double PI = 3.14;

boolean isStudent = true;
```

In the above example, `int`, `final`, `double` and `boolean`
are Java keywords.

## Classification of Keywords

| Category | Keywords |
|----------|----------|
| Access Modifiers | public, private, protected |
| Data Types | int, float, double, char, boolean |
| Object-Oriented | class, this, super, new |
| Inheritance | extends, implements |
| Control Flow | if, else, switch, case |
| Looping | for, while, do |
| Jump Statements | break, continue, return |
| Exception Handling | try, catch, finally, throw, throws |
| Other Modifiers | static, final, abstract |
| Multithreading | synchronized, volatile |
| Package Management | package, import |

### Important Interview Points

- Reserved keywords have predefined meanings.
- Java is case-sensitive.
- `true`, `false` and `null` are literals.
- `String` is a class.
- `main` is a method name.
- `System` is a predefined class.
- `const` and `goto` are reserved but unused.
- `var` is a contextual keyword.

---

<!-- ================= THIS KEYWORD ================= -->

# 02. this Keyword

## Definition

The `this` keyword refers to the current object of a class.

## Uses of this Keyword

- Access current object variables.
- Resolve naming conflicts.
- Invoke current object methods.
- Invoke another constructor of the same class.
- Pass the current object as an argument.
- Return the current object.

## Coding Example

```java
class Student {

    // Instance variable
    String name;

    // Parameterized constructor
    Student(String name) {

        // Resolve naming conflict
        this.name = name;
    }

    // Instance method
    void display() {

        IO.println(this.name);
    }
}

void main() {

    // Create Student object
    Student s1 = new Student("Jayesh");

    // Call instance method
    s1.display();
}
```

### Output

```text
Jayesh
```

## Understanding this.name = name

| Expression | Meaning |
|------------|---------|
| this.name | Instance variable |
| = | Assignment operator |
| name | Constructor parameter |

---

<!-- ================= THIS CONSTRUCTOR ================= -->

# 03. this() Constructor Invocation

The `this()` constructor invocation is used to call another
constructor within the same class.

This technique is called constructor chaining.

```java
class Student {

    String name;

    // No-argument constructor
    Student() {

        // Call parameterized constructor
        this("Guest");
    }

    // Parameterized constructor
    Student(String name) {

        this.name = name;
    }
}

void main() {

    Student s1 = new Student();

    IO.println(s1.name);
}
```

### Output

```text
Guest
```

## Advantages

- Reduces duplicate initialization code.
- Improves code reusability.
- Simplifies constructor initialization.
- Improves maintainability.

---

<!-- ================= SUPER KEYWORD ================= -->

# 04. super Keyword

## Definition

The `super` keyword is used in a subclass to access members
of its immediate superclass.

## Uses of super Keyword

- Access superclass variables.
- Invoke superclass methods.
- Invoke superclass constructors.

## Coding Example

```java
class Person {

    String name;

    Person(String name) {

        this.name = name;
    }

    void display() {

        IO.println("Parent method");
    }
}

class Student extends Person {

    int rollNo;

    Student(String name, int rollNo) {

        // Invoke parent constructor
        super(name);

        // Initialize child field
        this.rollNo = rollNo;
    }

    void show() {

        // Access parent method
        super.display();

        // Access inherited field
        IO.println(super.name);

        IO.println(this.rollNo);
    }
}

void main() {

    Student s1 = new Student("Jayesh", 101);

    s1.show();
}
```

### Output

```text
Parent method
Jayesh
101
```

## this vs super

| this | super |
|------|-------|
| Refers to current object | Accesses superclass implementation |
| Accesses current object fields | Accesses superclass fields |
| Calls current object methods | Calls superclass methods |
| this() calls same-class constructor | super() calls parent constructor |
| Cannot be used in static context | Cannot be used in static context |

> Interview Note: A constructor cannot contain both an explicit
> this() and an explicit super() constructor invocation.

---

<!-- ================= STATIC KEYWORD ================= -->

# 05. static Keyword

## Definition

The `static` keyword is used to declare class-level members
that belong to the class and are shared across its instances.

## Uses of static

- Static variables
- Static methods
- Static initialization blocks
- Static nested classes

## Coding Example

```java
class Student {

    // Shared class-level variable
    static String college = "DYP";

    // Shared object counter
    static int count = 0;

    // Instance variable
    String name;

    Student(String name) {

        this.name = name;

        // Increment shared counter
        count++;
    }

    // Static method
    static void displayCount() {

        IO.println("Total Students: " + count);
    }
}

void main() {

    Student s1 = new Student("Jayesh");

    Student s2 = new Student("Rahul");

    Student s3 = new Student("Asha");

    // Access static method using class name
    Student.displayCount();
}
```

### Output

```text
Total Students: 3
```

## Static vs Non-Static

| Static | Non-Static |
|--------|------------|
| Belongs to class | Belongs to object |
| Shared class-level state | Individual object state |
| Accessed using class name | Accessed through an object |
| No implicit current object | Has current object |
| Cannot directly use this | Can use this |

## Important Interview Points

- A constructor cannot be static.
- Static methods can be overloaded.
- Static methods can be hidden.
- Static methods cannot be overridden.
- Static methods need an object reference to access instance fields.
- Static initialization occurs during class initialization.

---

<!-- ================= FINAL KEYWORD ================= -->

# 06. final Keyword

## Definition

The `final` keyword is a non-access modifier used to
apply restrictions to variables, methods and classes.

## Types of Usage

| Usage | Restriction |
|-------|-------------|
| Final Variable | Cannot be reassigned after initialization |
| Final Method | Cannot be overridden |
| Final Class | Cannot be inherited |
| Final Constructor | Not allowed |

## Final Variable Example

```java
void main() {

    final int MAX_MARKS = 100;

    IO.println(MAX_MARKS);

    // MAX_MARKS = 200;
    // Compile-time error
}
```

## Final Method Example

```java
class Parent {

    final void display() {

        IO.println("Final method");
    }
}

class Child extends Parent {

    // Overriding display() is prohibited
}

void main() {

    new Child().display();
}
```

## Final Class Example

```java
final class Bank {

    void display() {

        IO.println("Bank details");
    }
}

void main() {

    new Bank().display();
}
```

## Final Reference Example

```java
class Student {

    String name;
}

void main() {

    final Student s1 = new Student();

    // Modifying object state is allowed
    s1.name = "Jayesh";

    s1.name = "Rahul";

    IO.println(s1.name);

    // s1 = new Student();
    // Reassignment is prohibited
}
```

### Output

```text
Rahul
```

> A final reference prevents reassignment but does not
> automatically make an object immutable.

---

<!-- ================= FINAL FINALLY FINALIZE ================= -->

# 07. final vs finally vs finalize()

| Feature | final | finally | finalize() |
|---------|-------|---------|------------|
| Type | Keyword | Keyword | Method |
| Purpose | Restrictions | Cleanup | Historical cleanup |
| Used With | Variables, methods, classes | Exception handling | Object lifecycle |
| Status | Supported | Supported | Deprecated for removal |

## Coding Example

```java
void main() {

    final int number = 10;

    try {

        int divisor = 0;

        IO.println(number / divisor);

    } catch (ArithmeticException e) {

        IO.println("Cannot divide by zero");

    } finally {

        IO.println("Execution completed");
    }
}
```

### Output

```text
Cannot divide by zero
Execution completed
```

### Important Notes

- `final` applies restrictions.
- `finally` normally executes when leaving a try statement.
- `finalize()` is unreliable and deprecated for removal.
- Modern Java uses explicit resource management and
  try-with-resources where appropriate.

---

<!-- ================= TOKENS ================= -->

# 08. Tokens in Java

## Definition

A token is the smallest meaningful lexical unit of
a Java program recognized during lexical analysis.

## Types of Tokens

```mermaid
flowchart TD
    A[Java Tokens]
    A --> B[Keywords]
    A --> C[Identifiers]
    A --> D[Literals]
    A --> E[Operators]
    A --> F[Separators]
```

## Example

```java
int age = 21;
```

| Token | Category |
|-------|----------|
| int | Keyword |
| age | Identifier |
| = | Operator |
| 21 | Literal |
| ; | Separator |

**Total Tokens = 5**

## Important Points

- Comments are not tokens.
- Whitespace is not a token.
- String literals are individual tokens.
- Operators such as ++ and -- are individual tokens.

---

<!-- ================= IDENTIFIERS ================= -->

# 09. Identifiers

## Definition

Identifiers are programmer-defined names used to identify
classes, methods, variables and other program elements.

## Identifier Rules

- Cannot start with a digit.
- Cannot contain spaces.
- Cannot use reserved keywords.
- Can contain letters and digits.
- Can contain underscores and dollar signs.
- Java identifiers are case-sensitive.
- A single underscore cannot be an ordinary identifier.

## Valid Identifiers

```java
int age = 21;

int studentAge = 22;

int _marks = 90;

int marks1 = 85;
```

## Invalid Identifiers

```java
// int 1age = 21;

// int student name = 10;

// int class = 50;

// int _ = 100;
```

## Java Naming Conventions

| Element | Convention | Example |
|---------|------------|---------|
| Class | PascalCase | StudentDetails |
| Method | camelCase | calculateSalary() |
| Variable | camelCase | studentName |
| Constant | UPPER_SNAKE_CASE | MAX_MARKS |
| Package | Lowercase | com.jayesh.student |

---

<!-- ================= LITERALS ================= -->

# 10. Literals

## Definition

A literal is a source-code representation of a fixed
value written directly inside a Java program.

## Types of Literals

| Type | Example |
|------|---------|
| Integer | 100 |
| Long | 10000L |
| Floating Point | 10.5F |
| Double | 85.75 |
| Character | 'A' |
| String | "Jayesh" |
| Boolean | true, false |
| Null | null |

## Integer Literal Number Systems

| Number System | Base | Example | Decimal Value |
|---------------|------|---------|---------------|
| Decimal | 10 | 10 | 10 |
| Binary | 2 | 0b1010 | 10 |
| Octal | 8 | 012 | 10 |
| Hexadecimal | 16 | 0xA | 10 |

## Coding Example

```java
void main() {

    int decimal = 10;

    int binary = 0b1010;

    int octal = 012;

    int hexadecimal = 0xA;

    IO.println(decimal);

    IO.println(binary);

    IO.println(octal);

    IO.println(hexadecimal);
}
```

### Output

```text
10
10
10
10
```

## Escape Sequences

| Escape Sequence | Purpose |
|-----------------|---------|
| `\n` | New Line |
| `\t` | Horizontal Tab |
| `\\` | Backslash |
| `\"` | Double Quote |
| `\'` | Single Quote |
| `\b` | Backspace |
| `\r` | Carriage Return |

---

<!-- ================= VARIABLES ================= -->

# 11. Variables in Java

## Definition

A variable is a named storage location of a specific
type used to hold a value during program execution.

## Variable Syntax

```java
int age = 21;
```

| Component | Meaning |
|-----------|---------|
| int | Data Type |
| age | Variable Name |
| = | Assignment Operator |
| 21 | Literal |
| ; | Separator |

## Variable Operations

```java
void main() {

    // Declaration
    int age;

    // First assignment
    age = 21;

    // Reassignment
    age = 22;

    // Declaration with initialization
    int marks = 90;

    IO.println(age);

    IO.println(marks);
}
```

## Important Terminology

| Term | Meaning |
|------|---------|
| Declaration | Declaring a variable |
| Initialization | Providing an initial value |
| Assignment | Assigning a value |
| Reassignment | Updating an existing value |
| Redeclaration | Declaring the same name again |

---

<!-- ================= VARIABLE TYPES ================= -->

# 12. Types of Variables

## Main Types

- Local Variable
- Instance Variable
- Static Variable
- Method and Constructor Parameters

```mermaid
flowchart TD
    A[Java Variables]

    A --> B[Local Variables]
    A --> C[Instance Variables]
    A --> D[Static Variables]
    A --> E[Parameters]

    B --> F[Method or Block]
    C --> G[Individual Object]
    D --> H[Shared Class Member]
    E --> I[Receive Argument Values]
```

## Comparison

| Feature | Local | Instance | Static |
|---------|-------|----------|--------|
| Declaration | Inside method or block | Inside class | Inside class with static |
| Belongs To | Method invocation | Object | Class |
| Default Value | No | Yes | Yes |
| Copies | Per invocation | Per object | Per loaded class |
| Access Modifier | Not allowed | Allowed | Allowed |

## Coding Example

```java
class Employee {

    // Static variable
    static String company = "ABC Technologies";

    // Instance variables
    String name;

    int salary;

    // Parameterized constructor
    Employee(String name, int salary) {

        this.name = name;

        this.salary = salary;
    }

    void calculateSalary() {

        // Local variable
        int bonus = 5000;

        int totalSalary = salary + bonus;

        IO.println(name);

        IO.println(company);

        IO.println(totalSalary);
    }
}

void main() {

    Employee e1 = new Employee("Jayesh", 40000);

    e1.calculateSalary();
}
```

### Output

```text
Jayesh
ABC Technologies
45000
```

---

<!-- ================= SCOPE AND LIFETIME ================= -->

# 13. Variable Scope and Lifetime

## Scope

Scope determines where a variable name can be accessed
within the source code.

## Lifetime

Lifetime determines how long the associated storage
exists during program execution.

## Example

```java
void main() {

    int a = 10;

    if (a > 5) {

        int b = 20;

        IO.println(a);

        IO.println(b);
    }

    // IO.println(b);
    // Compile-time error because b is out of scope
}
```

## Types of Scope

- Class Scope
- Method Scope
- Block Scope
- Parameter Scope

---

<!-- ================= VARIABLE SHADOWING ================= -->

# 14. Variable Shadowing

## Definition

Variable shadowing occurs when a local variable or parameter
has the same name as a field and hides that field from
ordinary name access.

```java
class Student {

    int marks = 80;

    void display() {

        int marks = 90;

        // Local variable
        IO.println(marks);

        // Instance variable
        IO.println(this.marks);
    }
}

void main() {

    new Student().display();
}
```

### Output

```text
90
80
```

---

<!-- ================= VAR KEYWORD ================= -->

# 15. var and Type Inference

## Definition

The `var` contextual keyword enables local variable type
inference. The compiler determines the variable's type
from its initializer during compilation.

```java
void main() {

    var name = "Jayesh";

    var age = 21;

    var cgpa = 8.86;

    var active = true;

    IO.println(name);

    IO.println(age);

    IO.println(cgpa);

    IO.println(active);
}
```

## Inferred Types

| Variable | Inferred Type |
|----------|---------------|
| name | String |
| age | int |
| cgpa | double |
| active | boolean |

## Invalid Examples

```java
// var x;

// var value = null;

// var age = 21;
// age = "Jayesh";
```

### Important Points

- Introduced in Java 10.
- Requires an initializer for ordinary local declarations.
- Type is determined at compile time.
- Cannot be used as an ordinary instance field type.
- Java remains statically typed.

---

<!-- ================= ACCESS MODIFIERS ================= -->

# 16. Access Modifiers

## Definition

Access modifiers control the visibility and accessibility
of classes, constructors, methods and fields.

## Access Modifier Comparison

| Modifier | Same Class | Same Package | Subclass Outside Package | Other Package |
|----------|------------|--------------|--------------------------|---------------|
| public | Yes | Yes | Yes | Yes |
| protected | Yes | Yes | Yes* | No |
| Package-private | Yes | Yes | No | No |
| private | Yes | No | No | No |

*Protected access outside a package is subject to subclass
and qualifying-reference rules.

## Coding Example

```java
class BankAccount {

    // Private data
    private int balance = 10000;

    // Public method
    public void deposit(int amount) {

        if (amount > 0) {

            balance += amount;
        }
    }

    public int getBalance() {

        return balance;
    }
}

void main() {

    BankAccount account = new BankAccount();

    account.deposit(5000);

    IO.println(account.getBalance());
}
```

### Output

```text
15000
```

---

<!-- ================= DATA TYPES ================= -->

# 17. Data Types

## Definition

A data type specifies the kind of values a variable can hold
and the operations that can be performed on those values.

## Classification

```mermaid
flowchart TD
    A[Java Data Types]

    A --> B[Primitive Types]
    A --> C[Reference Types]

    B --> D[Integer Types]
    B --> E[Floating Point Types]
    B --> F[Character]
    B --> G[Boolean]

    D --> H[byte, short, int, long]
    E --> I[float, double]

    C --> J[Classes]
    C --> K[Arrays]
    C --> L[Interfaces]
    C --> M[Strings]
```

## Eight Primitive Data Types

| Data Type | Size | Field Default Value |
|-----------|------|---------------------|
| byte | 8 bits | 0 |
| short | 16 bits | 0 |
| int | 32 bits | 0 |
| long | 64 bits | 0L |
| float | 32 bits | 0.0F |
| double | 64 bits | 0.0D |
| char | 16 bits | '\u0000' |
| boolean | Storage unspecified | false |

> Default values apply to fields and array elements.
> Local variables must be assigned before reading.

## Coding Example

```java
void main() {

    byte age = 21;

    short admissionYear = 2024;

    int rollNo = 101;

    long registrationId = 9876543210L;

    float cgpa = 8.86F;

    double percentage = 81.50;

    char grade = 'A';

    boolean isPlaced = false;

    String name = "Jayesh Gujar";

    IO.println(name);
    IO.println(age);
    IO.println(admissionYear);
    IO.println(rollNo);
    IO.println(registrationId);
    IO.println(cgpa);
    IO.println(percentage);
    IO.println(grade);
    IO.println(isPlaced);
}
```

## Primitive vs Reference Types

| Primitive | Reference |
|-----------|-----------|
| Stores primitive values | Stores references |
| Eight primitive types | Classes, interfaces and arrays |
| Cannot store null | Can store null |
| Example int | Example Integer |
| Example char | Example String |

---

<!-- ================= TYPE CASTING ================= -->

# 18. Type Casting and Type Promotion

## Definition

Type conversion is the process of converting a value
from one data type into another.

## Types

### 1. Widening Conversion

Automatic conversion to a compatible wider numeric type.

```java
void main() {

    int number = 100;

    double result = number;

    IO.println(result);
}
```

Output:

```text
100.0
```

### 2. Narrowing Conversion

Explicit conversion to a narrower numeric type.

```java
void main() {

    double price = 99.99;

    int result = (int) price;

    IO.println(result);
}
```

Output:

```text
99
```

## Numeric Promotion

| Expression | Result Type |
|------------|-------------|
| byte + byte | int |
| short + short | int |
| char + char | int |
| int + long | long |
| long + float | float |
| float + double | double |

## Example

```java
void main() {

    byte a = 10;

    byte b = 20;

    // Arithmetic promotes operands to int
    int sum = a + b;

    IO.println(sum);
}
```

## Overflow Example

```java
void main() {

    byte number = 127;

    number++;

    IO.println(number);
}
```

Output:

```text
-128
```

---

<!-- ================= OPERATORS ================= -->

# 19. Operators in Java

## Definition

Operators are symbols used to perform operations on
one or more operands.

## Types of Operators

| Operator Type | Operators |
|---------------|-----------|
| Arithmetic | + - * / % |
| Relational | < > <= >= |
| Equality | == != |
| Assignment | = += -= *= /= %= |
| Unary | ++ -- ! ~ |
| Logical | && \|\| ! |
| Bitwise | & \| ^ ~ |
| Shift | << >> >>> |
| Ternary | ? : |
| Type Comparison | instanceof |

## 19.1 Arithmetic Operators

```java
void main() {

    int a = 10;

    int b = 3;

    IO.println(a + b); // 13
    IO.println(a - b); // 7
    IO.println(a * b); // 30
    IO.println(a / b); // 3
    IO.println(a % b); // 1
}
```

## 19.2 Relational Operators

```java
void main() {

    int a = 10;

    int b = 20;

    IO.println(a > b);  // false
    IO.println(a < b);  // true
    IO.println(a == b); // false
    IO.println(a != b); // true
    IO.println(a >= b); // false
    IO.println(a <= b); // true
}
```

## 19.3 Assignment Operators

```java
void main() {

    int balance = 10000;

    // Deposit
    balance += 5000;

    // Withdrawal
    balance -= 2000;

    IO.println(balance);
}
```

Output:

```text
13000
```

## 19.4 Unary Operators

```java
void main() {

    int a = 10;

    IO.println(a++); // 10

    IO.println(a);   // 11

    IO.println(++a); // 12

    IO.println(a--); // 12

    IO.println(--a); // 10
}
```

### Pre-Increment vs Post-Increment

| Pre-Increment | Post-Increment |
|---------------|----------------|
| ++a | a++ |
| Produces updated value | Produces previous value |
| Increment before value is used | Returns old value and increments |

## 19.5 Logical Operators

```java
void main() {

    int age = 21;

    double cgpa = 8.86;

    boolean eligible = age >= 18 && cgpa >= 7;

    IO.println(eligible);
}
```

Output:

```text
true
```

### Truth Table

| A | B | A && B | A \|\| B |
|---|---|--------|----------|
| true | true | true | true |
| true | false | false | true |
| false | true | false | true |
| false | false | false | false |

## 19.6 Bitwise Operators

```java
void main() {

    int a = 5;

    int b = 3;

    IO.println(a & b); // 1

    IO.println(a | b); // 7

    IO.println(a ^ b); // 6

    IO.println(~a);    // -6
}
```

## 19.7 Shift Operators

```java
void main() {

    IO.println(5 << 1);   // 10

    IO.println(20 >> 1);  // 10

    IO.println(-8 >>> 1); // 2147483644
}
```

## 19.8 Ternary Operator

### Syntax

```java
// condition ? valueIfTrue : valueIfFalse
```

### Example

```java
void main() {

    int marks = 75;

    String result = marks >= 40 ? "Pass" : "Fail";

    IO.println(result);
}
```

Output:

```text
Pass
```

## 19.9 instanceof Operator

```java
void main() {

    Object value = "Java";

    IO.println(value instanceof String);
}
```

Output:

```text
true
```

---

<!-- ================= OPERATOR PRECEDENCE ================= -->

# 20. Operator Precedence and Associativity

## Operator Precedence

Determines how operators are grouped in an expression.

```java
void main() {

    IO.println(10 + 5 * 2);   // 20

    IO.println((10 + 5) * 2); // 30
}
```

## Precedence Table

| Priority | Operators |
|----------|-----------|
| 1 | Postfix increment and decrement |
| 2 | Unary operators and casts |
| 3 | * / % |
| 4 | + - |
| 5 | << >> >>> |
| 6 | < > <= >= instanceof |
| 7 | == != |
| 8 | Bitwise AND |
| 9 | Bitwise XOR |
| 10 | Bitwise OR |
| 11 | Logical AND |
| 12 | Logical OR |
| 13 | Ternary operator |
| 14 | Assignment operators |

## Short-Circuit Evaluation

```java
void main() {

    int number = 0;

    boolean result =
        number != 0 && 100 / number > 5;

    IO.println(result);
}
```

Output:

```text
false
```

The second condition is skipped because the first
condition is false.

---

<!-- ================= SCANNER CLASS ================= -->

# 21. Scanner Class

## Definition

Scanner is a predefined class available in the
`java.util` package used to read and parse input
from sources such as keyboards, files and strings.

## Scanner Syntax

```java
Scanner sc = new Scanner(System.in);
```

| Component | Purpose |
|-----------|---------|
| Scanner | Class and reference type |
| sc | Reference variable |
| new | Object creation keyword |
| Scanner(System.in) | Constructor invocation |
| System.in | Standard input stream |

## Scanner Methods

| Method | Return Type |
|--------|-------------|
| nextByte() | byte |
| nextShort() | short |
| nextInt() | int |
| nextLong() | long |
| nextFloat() | float |
| nextDouble() | double |
| nextBoolean() | boolean |
| next() | String |
| nextLine() | String |
| hasNextInt() | boolean |
| close() | void |

## Coding Example

```java
void main() {

    // Create Scanner object
    Scanner sc = new Scanner(System.in);

    IO.print("Enter first number: ");

    int a = sc.nextInt();

    IO.print("Enter second number: ");

    int b = sc.nextInt();

    int sum = a + b;

    IO.println("Addition = " + sum);

    // Close after completing input operations
    sc.close();
}
```

## next() vs nextLine()

| next() | nextLine() |
|--------|------------|
| Reads next token | Reads remaining line |
| Uses delimiter pattern | Uses line boundaries |
| Usually stops at whitespace | Accepts spaces |
| Suitable for a single word | Suitable for full name |

## Scanner Newline Problem

```java
void main() {

    Scanner sc = new Scanner(System.in);

    IO.print("Enter age: ");

    int age = sc.nextInt();

    // Consume remaining current line
    sc.nextLine();

    IO.print("Enter full name: ");

    String name = sc.nextLine();

    IO.println(name);

    IO.println(age);

    sc.close();
}
```

## Common Scanner Exceptions

| Exception | Reason |
|-----------|--------|
| InputMismatchException | Incorrect input type or range |
| NoSuchElementException | Required input unavailable |
| IllegalStateException | Scanner already closed |
| NumberFormatException | Invalid numeric string conversion |

---

<!-- ================= MODERN JAVA INPUT OUTPUT ================= -->

# 22. Modern Java Input and Output

Modern Java provides the `IO` class for convenient
console input and output operations.

## Important Methods

| Method | Purpose |
|--------|---------|
| IO.print() | Print without automatic newline |
| IO.println() | Print with newline |
| IO.readln() | Read a complete line |
| Integer.parseInt() | Convert String into int |
| Double.parseDouble() | Convert String into double |
| Float.parseFloat() | Convert String into float |
| Long.parseLong() | Convert String into long |

## Coding Example

```java
void main() {

    String name = IO.readln("Enter name: ");

    int age = Integer.parseInt(
        IO.readln("Enter age: ").trim()
    );

    double cgpa = Double.parseDouble(
        IO.readln("Enter CGPA: ").trim()
    );

    IO.println("Name: " + name);

    IO.println("Age: " + age);

    IO.println("CGPA: " + cgpa);
}
```

## Input Processing Visualization

```mermaid
flowchart TD
    A[User Input] --> B[IO.readln]
    B --> C[String Value]
    C --> D[Parse Required Data Type]
    D --> E[Store in Variable]
    E --> F[Perform Operation]
    F --> G[Display Output]
```

---

<!-- ================= JAVA 27 FEATURES ================= -->

# 23. Modern Java 27 Features

## Development Environment

| Component | Technology |
|-----------|------------|
| Target Java Version | Java 27 |
| IDE | Visual Studio Code |
| Terminal | PowerShell |
| Version Control | Git |
| Repository | GitHub |

## Modern Programming Features Studied

- Compact source files
- Instance main methods
- Simplified console input and output
- Local variable type inference
- Flexible constructor bodies
- Modern switch expressions
- Improved JVM memory management
- Compact object headers
- G1 Garbage Collector improvements

## Modern Java Program

```java
int add(int a, int b) {

    return a + b;
}

void main() {

    int a = Integer.parseInt(
        IO.readln("Enter first number: ").trim()
    );

    int b = Integer.parseInt(
        IO.readln("Enter second number: ").trim()
    );

    IO.println("Result = " + add(a, b));
}
```

> Compact source files, instance main methods and the IO
> class became permanent features in Java 25 and remain
> available in Java 27.

## Java 27 Improvements

- G1 as the default garbage collector across environments.
- Compact object headers enabled by default in HotSpot.
- Primitive type pattern matching improvements (Preview).
- Structured concurrency improvements (Preview).
- Lazy constants improvements (Preview).
- JDK Flight Recorder data redaction.
- Vector API improvements (Incubator).

---

<!-- ================= PRACTICAL PROJECT ================= -->

# 24. Practical Mini Project — Placement Eligibility Checker

## Problem Statement

Develop a Java program that accepts student details
and checks placement eligibility based on example
recruitment criteria.

## Eligibility Criteria

- Minimum CGPA of 7.0
- Minimum diploma percentage of 60%
- Zero active backlogs

## Source Code

```java
void main() {

    // Define eligibility criteria
    final double MIN_CGPA = 7.0;

    final double MIN_PERCENTAGE = 60.0;

    // Accept student information
    String name = IO.readln("Enter name: ");

    double cgpa = Double.parseDouble(
        IO.readln("Enter CGPA: ").trim()
    );

    double percentage = Double.parseDouble(
        IO.readln("Enter percentage: ").trim()
    );

    int backlogs = Integer.parseInt(
        IO.readln("Enter backlogs: ").trim()
    );

    // Check eligibility using logical operators
    boolean eligible =
        cgpa >= MIN_CGPA &&
        percentage >= MIN_PERCENTAGE &&
        backlogs == 0;

    // Determine result using ternary operator
    String result = eligible
        ? "Eligible"
        : "Not Eligible";

    // Display result
    IO.println(name + " is " + result);
}
```

## Sample Output

```text
Enter name: Jayesh Gujar
Enter CGPA: 8.86
Enter percentage: 81
Enter backlogs: 0

Jayesh Gujar is Eligible
```

## Concepts Applied

- Variables
- Data Types
- final Keyword
- Wrapper Classes
- Type Conversion
- Relational Operators
- Logical Operators
- Ternary Operator
- Modern Java Input and Output

---

<!-- ================= CODING PRACTICE ================= -->

# 25. Coding Practice Checklist

## 🟢 Basic Level

- [ ] Print student information using all data types.
- [ ] Demonstrate local, instance and static variables.
- [ ] Demonstrate variable declaration and reassignment.
- [ ] Demonstrate different integer literals.
- [ ] Perform arithmetic operations.
- [ ] Perform widening and narrowing conversions.
- [ ] Calculate simple interest.
- [ ] Convert Celsius to Fahrenheit.
- [ ] Calculate area and perimeter of a rectangle.
- [ ] Calculate average of three numbers.

## 🟡 Intermediate Level

- [ ] Swap two numbers using a temporary variable.
- [ ] Swap two numbers without a temporary variable.
- [ ] Check even or odd using ternary operator.
- [ ] Find maximum of three numbers.
- [ ] Calculate student percentage.
- [ ] Design a salary calculator.
- [ ] Design a shopping bill calculator.
- [ ] Count objects using static variables.
- [ ] Demonstrate constructor chaining.
- [ ] Demonstrate variable shadowing.

## 🔴 Interview Level

- [ ] Demonstrate this and super keywords.
- [ ] Demonstrate final reference modification.
- [ ] Solve pre-increment and post-increment questions.
- [ ] Demonstrate short-circuit evaluation.
- [ ] Perform bitwise operations.
- [ ] Demonstrate integer overflow.
- [ ] Demonstrate automatic type promotion.
- [ ] Reverse a three-digit number.
- [ ] Calculate sum of digits.
- [ ] Build a student registration system.

---

<!-- ================= CODING WORKBOOK ================= -->

# 26. Interactive Coding Workbook

📘 [Day 2 — 50 Practical Coding Questions](./Java_Day_2_Coding_Lab.html)

The workbook contains:

- Practical Java coding questions
- Topic-wise programming exercises
- Hidden hints
- Unlockable solutions
- Expected outputs
- Coding practice areas
- Progress tracking

---

<!-- ================= LEETCODE ================= -->

# 27. LeetCode Practice

| No. | Problem | Difficulty | Status |
|-----|---------|------------|--------|
| 2235 | [Add Two Integers](https://leetcode.com/problems/add-two-integers/) | Easy | ⏳ Pending |
| 2469 | [Convert the Temperature](https://leetcode.com/problems/convert-the-temperature/) | Easy | ⏳ Pending |
| 2413 | [Smallest Even Multiple](https://leetcode.com/problems/smallest-even-multiple/) | Easy | ⏳ Pending |
| 2651 | [Calculate Delayed Arrival Time](https://leetcode.com/problems/calculate-delayed-arrival-time/) | Easy | ⏳ Pending |
| 1281 | [Subtract Product and Sum of Digits](https://leetcode.com/problems/subtract-the-product-and-sum-of-digits-of-an-integer/) | Easy | ⏳ Pending |

---

<!-- ================= INTERVIEW REVISION ================= -->

# 28. Important Interview Questions

| No. | Question | Short Answer |
|-----|----------|--------------|
| 01 | What is a keyword? | A predefined word with a special meaning. |
| 02 | What is an identifier? | A programmer-defined name. |
| 03 | What is a token? | Smallest meaningful lexical unit. |
| 04 | What is a literal? | A value written directly in source code. |
| 05 | What is this? | Reference to the current object. |
| 06 | What is super? | Access to superclass members. |
| 07 | What is static? | Class-level membership. |
| 08 | Can constructors be static? | No. |
| 09 | Can constructors be final? | No. |
| 10 | Can static methods be overridden? | No, they can be hidden. |
| 11 | Can final methods be overloaded? | Yes. |
| 12 | What is variable shadowing? | A declaration hides another name. |
| 13 | What is variable scope? | Region where a name is accessible. |
| 14 | What is variable lifetime? | Duration of associated storage. |
| 15 | What is var? | Local variable type inference. |
| 16 | How many primitive types exist? | Eight. |
| 17 | Is String primitive? | No, it is a class. |
| 18 | Can int store null? | No. |
| 19 | Can Integer store null? | Yes. |
| 20 | What is the size of char? | 16 bits. |
| 21 | What is type casting? | Explicit conversion between compatible types. |
| 22 | What is type promotion? | Automatic conversion of operands. |
| 23 | What is an operator? | A symbol representing an operation. |
| 24 | What is an operand? | A value on which an operator acts. |
| 25 | What is short-circuit evaluation? | Skipping unnecessary operand evaluation. |
| 26 | What is Scanner? | An input parsing utility class. |
| 27 | What is System.in? | Standard input stream. |
| 28 | What is IO.readln()? | A line-based input method. |
| 29 | What is the return type of IO.readln()? | String. |
| 30 | Can main be non-static in modern Java? | Yes, eligible instance main methods are supported. |

---

<!-- ================= EXECUTION COMMANDS ================= -->

# 29. How to Run Java Programs

## Check Java Version

```powershell
java --version
```

## Check Java Compiler Version

```powershell
javac --version
```

## Compile Java Program

```powershell
javac Student.java
```

## Execute Compiled Program

```powershell
java Student
```

## Direct Source File Execution

```powershell
java Student.java
```

---

<!-- ================= LEARNING OUTCOMES ================= -->

# 30. Learning Outcomes

By the end of Day 02, I have studied how to:

- Understand Java keywords and their applications.
- Differentiate keywords, identifiers, tokens and literals.
- Resolve naming conflicts using this and super.
- Understand class-level and object-level members.
- Apply restrictions using final.
- Declare and initialize variables correctly.
- Understand variable scope, lifetime and shadowing.
- Select appropriate data types.
- Perform type casting and automatic type promotion.
- Apply arithmetic, relational and logical operators.
- Understand bitwise and shift operations.
- Use Scanner for dynamic input.
- Use modern Java input and output methods.
- Predict program output and identify common coding mistakes.
- Apply Java fundamentals to practical programming problems.

---

<!-- ================= RESOURCES ================= -->

# 📖 Learning Resources

- [Official Java Documentation](https://docs.oracle.com/en/java/)
- [Java 27 Documentation](https://docs.oracle.com/en/java/javase/27/)
- [Java Language Specification](https://docs.oracle.com/javase/specs/jls/se27/html/index.html)
- [Oracle JDK 27 Release Notes](https://www.oracle.com/java/technologies/javase/27-relnote-issues.html)
- [Java Learning Platform](https://dev.java/)
- [LeetCode](https://leetcode.com/)

---

<!-- ================= PROGRESS TRACKER ================= -->

# 📈 Preparation Progress

| Day | Topics | Status |
|-----|--------|--------|
| Day 01 | Java Basics, JVM, Classes, Objects, Methods, Constructors and Memory Management | ✅ Covered |
| Day 02 | Keywords, Tokens, Variables, Data Types, Operators and Input/Output | ✅ Theory Covered |
| Day 02 | Practical Coding and Interview Preparation | 🚀 In Progress |
| Day 03 | Upcoming Concepts | ⏳ Pending |

---

<!-- ================= PERSONAL INFORMATION ================= -->

## 👨‍💻 Author

**Jayesh Gujar**

Final-Year Computer Science Engineering Student

🎯 Aspiring Java Full Stack Developer

- [GitHub](https://github.com/JayeshGujar327)
- [LinkedIn](https://www.linkedin.com/in/jayesh-gujar-943626315/)
- [LeetCode](https://leetcode.com/u/Jayesh327/)
- [Portfolio](https://thejayeshport1.netlify.app/)

---

## 🔗 Navigation

⬅️ [Day 01](../Day-01/)

🏠 [Main Repository](../)

➡️ [Day 03](../Day-03/)

---

> Consistency, practical implementation and continuous
> improvement are the foundations of my Java preparation journey.

<!-- ================= END OF DAY 02 ================= -->