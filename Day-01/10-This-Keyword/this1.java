// This program demonstrates the this keyword, parameterized constructor,
// instance variables, static variables, instance methods,
// final variables and final methods.

class this1 {

    // INSTANCE VARIABLES
    // Instance variables are declared inside the class but outside methods.
    // Every object gets its own separate copy of these variables.
    String name;
    int age;

    // STATIC VARIABLE
    // A static variable belongs to the class itself.
    // It is shared among all objects of the class.
    // Here, the company name is common to all employees.
    static String Company = "ABC Pvt Ltd";

    // PARAMETERIZED CONSTRUCTOR
    // A constructor is used to initialize an object.
    // It has the same name as the class and has no return type.
    // It is automatically called during object creation.
    // String name and int age are constructor parameters.
    public this1(String name, int age)
    {
        // THIS KEYWORD
        // The this keyword refers to the current object.
        // It differentiates instance variables from constructor
        // parameters when both have the same name.

        this.name = name;
        // this.name refers to the instance variable.
        // name refers to the constructor parameter.
        // The value passed through the parameter is assigned
        // to the instance variable of the current object.

        this.age = age;
        // this.age refers to the instance variable.
        // age refers to the constructor parameter.

        System.out.println("This is a constructor");
    }

    // INSTANCE METHOD (NON-STATIC METHOD)
    // An instance method belongs to an object of the class.
    // It can directly access instance variables and static variables.
    // It is called using an object reference.
    // void means this method does not return any value.
    void show()
    {
        // Accessing the instance variables of the current object.
        System.out.println("Name: " + name + ", Age: " + age);

        System.out.println("This is a show method");
    }

    // FINAL METHOD
    // A final method cannot be overridden by a child class.
    // It can be called multiple times.
    // Here, display() is also an instance method.
    final void display()
    {
        // FINAL LOCAL VARIABLE
        // A final variable cannot be reassigned after initialization.
        final int salary = 10000;

        // LOCAL VARIABLE
        // A local variable is declared inside a method,
        // constructor or block and is accessible within its scope.
        // Its value can be changed because it is not final.
        int bonus = 5000;

        // FINAL LOCAL VARIABLE
        // The total is calculated by adding salary and bonus.
        // Once initialized, total cannot be reassigned.
        final int total = salary + bonus;

        // Displaying salary, bonus and total salary.
        System.out.println("Salary: " + salary + ", Bonus: " + bonus + ", Total: " + total);

        System.out.println("This is a final method");
    }

    // MAIN METHOD
    // The main method is the entry point of this Java program.
    // public - Allows the method to be accessed publicly.
    // static - Allows the JVM to call it without creating an object.
    // void - Specifies that the method does not return a value.
    // main - Name of the entry-point method.
    // String[] args - Stores command-line arguments.
    public static void main(String[] args)
    {
        // ACCESSING STATIC VARIABLE
        // Static variables can be accessed directly using the class name.
        // Object creation is not required to access a static variable.
        System.out.println("Company: " + this1.Company);

        // OBJECT CREATION
        // this1 - Class name and reference type.
        // f1 - Object reference variable.
        // new - Keyword used to create a new object.
        // this1("Jayesh", 24) - Calls the parameterized constructor.
        // "Jayesh" and 24 are arguments passed to the constructor.
        this1 f1 = new this1("Jayesh", 24);

        // INSTANCE METHOD CALLING
        // Calling the show() method using the object reference f1.
        // It displays the name and age of the employee.
        f1.show();

        // FINAL METHOD CALLING
        // Calling the display() method using the object reference f1.
        // It calculates and displays salary, bonus and total salary.
        f1.display();
    }
}