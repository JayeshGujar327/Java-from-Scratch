// VARIABLES AND TYPES OF VARIABLES IN JAVA

// A variable is a named storage location
// used to store a value of a specific data type.

public class Variables {

    // Instance variables
    // Every object has its own copy.
    String name;
    int age;

    // Static variable
    // Shared among all objects of the class.
    static String company = "Deloitte";

    // Parameterized constructor
    // Initializes instance variables using the this keyword.
    Variables(String name, int age)
    {
        this.name = name;
        this.age = age;

        System.out.println("This is a constructor");
    }

    // Instance method
    void display()
    {
        // Local variable
        // Accessible only within this method.
        int salary = 25000;

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
    }

    public static void main(String[] args)
    {
        // Accessing static variable using class name.
        System.out.println("Company: " + Variables.company);

        // Object creation
        Variables v = new Variables("Jayesh", 34);

        // Calling instance method using object reference.
        v.display();
    }
}