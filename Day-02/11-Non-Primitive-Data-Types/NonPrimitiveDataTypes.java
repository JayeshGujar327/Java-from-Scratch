// NON-PRIMITIVE DATA TYPES IN JAVA

// Non-primitive data types are also called reference types.
// Reference variables store references to objects.
// They can also store null.

// Common examples:
// 1. String
// 2. Array
// 3. Class
// 4. Interface

// Interface declaration
interface Employee {

    void work();
}

// Class declaration
class Student implements Employee {

    String name;
    int age;

    // Parameterized constructor
    Student(String name, int age)
    {
        this.name = name;
        this.age = age;
    }

    // Instance method
    void display()
    {
        System.out.println("Student Name: " + name);
        System.out.println("Student Age: " + age);
    }

    // Implementation of interface method
    @Override
    public void work()
    {
        System.out.println("Working as a Java Developer");
    }
}

public class NonPrimitiveDataTypes {

    public static void main(String[] args)
    {
        // 1. STRING

        // String is a predefined class in Java.
        // It represents a sequence of characters.
        // String objects are immutable.

        String company = "Infosys";

        System.out.println("----- String -----");

        System.out.println("Company: " + company);
        System.out.println("Length: " + company.length());
        System.out.println("Uppercase: " + company.toUpperCase());

        // 2. ARRAY

        // An array stores multiple elements of the same type.
        // Array indexing starts from zero.
        // Arrays have a fixed length.

        int[] marks = {85, 90, 75, 88, 95};

        System.out.println("----- Array -----");

        System.out.println("First Subject: " + marks[0]);
        System.out.println("Second Subject: " + marks[1]);
        System.out.println("Third Subject: " + marks[2]);
        System.out.println("Fourth Subject: " + marks[3]);
        System.out.println("Fifth Subject: " + marks[4]);

        System.out.println("Array Length: " + marks.length);

        // 3. CLASS AND OBJECT

        // A class is a blueprint for creating objects.
        // An object is an instance of a class.
        // s1 stores a reference to the Student object.

        Student s1 = new Student("Jayesh", 22);

        System.out.println("----- Class and Object -----");

        s1.display();

        // 4. INTERFACE

        // An interface defines a contract for implementing classes.
        // An interface reference can refer to an object
        // of a class that implements the interface.

        Employee e1 = s1;

        System.out.println("----- Interface -----");

        e1.work();

        // 5. NULL REFERENCE

        // null indicates that the reference variable
        // currently does not refer to any object.

        String middleName = null;

        System.out.println("----- Null Reference -----");

        System.out.println("Middle Name: " + middleName);
    }
}