// DEFAULT VALUES IN JAVA

// Default values are automatically assigned by Java
// to instance variables, static variables and array elements.

// Local variables do not receive automatic default values.
// They must be initialized before accessing their values.

public class DefaultValues {

    // Instance variables without explicit initialization

    byte age;
    short employeeId;
    int salary;
    long population;
    float percentage;
    double balance;
    char grade;
    boolean isEmployee;

    // Reference type variables
    String employeeName;
    int[] marks;

    // Static variable
    static int count;

    // Non-static method to display default values
    void display()
    {
        System.out.println("----- Default Values -----");

        System.out.println("Byte: " + age);

        System.out.println("Short: " + employeeId);

        System.out.println("Integer: " + salary);

        System.out.println("Long: " + population);

        System.out.println("Float: " + percentage);

        System.out.println("Double: " + balance);

        // Default character is the null character.
        // Converting char into int to display its numeric value.
        System.out.println("Character: " + (int) grade);

        System.out.println("Boolean: " + isEmployee);

        System.out.println("String: " + employeeName);

        System.out.println("Array: " + marks);
    }

    public static void main(String[] args)
    {
        // Object creation
        DefaultValues obj = new DefaultValues();

        // Calling instance method
        obj.display();

        // Accessing static variable using class name
        System.out.println("Static Count: " + DefaultValues.count);

        // Local variable example
        // Local variables must be initialized before use.

        // int number;
        // System.out.println(number);
        // Compilation error: variable number might not have been initialized.

        // Array elements receive automatic default values
        int[] numbers = new int[5];

        System.out.println("----- Array Default Values -----");

        System.out.println("Index 0: " + numbers[0]);
        System.out.println("Index 1: " + numbers[1]);
        System.out.println("Index 2: " + numbers[2]);
        System.out.println("Index 3: " + numbers[3]);
        System.out.println("Index 4: " + numbers[4]);
    }
}
