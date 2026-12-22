// LITERALS IN JAVA

// A literal is a fixed value written directly
// inside the source code of a Java program.

public class Literals {

    public static void main(String[] args)
    {
        // String literal
        String employeeName = "Jayesh Gujar";

        // Integer literal
        int employeeId = 101;

        // Long literal
        long mobileNumber = 9876543210L;

        // Double literal
        double salary = 35000.50;

        // Float literal
        float performance = 89.5f;

        // Boolean literal
        boolean isPermanent = true;

        // Character literal
        char grade = 'A';

        // Null literal
        String middleName = null;

        // Displaying employee information
        System.out.println("----- Employee Details -----");

        System.out.println("Employee Name: " + employeeName);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Mobile Number: " + mobileNumber);
        System.out.println("Salary: " + salary);
        System.out.println("Performance: " + performance);
        System.out.println("Permanent Employee: " + isPermanent);
        System.out.println("Grade: " + grade);
        System.out.println("Middle Name: " + middleName);

        // Different representations of integer literals

        // Decimal literal - Base 10
        int decimal = 10;

        // Binary literal - Base 2
        int binary = 0b1010;

        // Octal literal - Base 8
        int octal = 012;

        // Hexadecimal literal - Base 16
        int hexadecimal = 0xA;

        System.out.println("----- Integer Literals -----");

        System.out.println("Decimal: " + decimal);
        System.out.println("Binary: " + binary);
        System.out.println("Octal: " + octal);
        System.out.println("Hexadecimal: " + hexadecimal);
    }
}