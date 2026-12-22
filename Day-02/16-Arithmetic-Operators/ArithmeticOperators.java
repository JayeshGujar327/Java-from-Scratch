import java.util.Scanner;

// ARITHMETIC OPERATORS IN JAVA
// Arithmetic operators are used to perform mathematical calculations.

// +  Addition
// -  Subtraction
// *  Multiplication
// /  Division
// %  Modulus (Remainder)

public class ArithmeticOperators {

    public static void main(String[] args)
    {
        // STEP 1 - Create Scanner object
        Scanner sc = new Scanner(System.in);

        // STEP 2 - Accept first number
        System.out.print("Enter first number: ");
        int firstValue = sc.nextInt();

        // STEP 3 - Accept second number
        System.out.print("Enter second number: ");
        int secondValue = sc.nextInt();

        // STEP 4 - Addition
        int addition = firstValue + secondValue;

        // STEP 5 - Subtraction
        int subtraction = firstValue - secondValue;

        // STEP 6 - Multiplication
        int multiplication = firstValue * secondValue;

        // STEP 7 - Display results
        System.out.println("\n----- Arithmetic Operations -----");

        System.out.println("Addition: " + addition);
        System.out.println("Subtraction: " + subtraction);
        System.out.println("Multiplication: " + multiplication);

        // STEP 8 - Check whether second number is zero
        // Integer division and modulus by zero cause ArithmeticException.

        if (secondValue != 0)
        {
            // STEP 9 - Integer division
            // Removes the fractional part.

            int division = firstValue / secondValue;

            // STEP 10 - Modulus
            // Returns the remainder after division.

            int remainder = firstValue % secondValue;

            // STEP 11 - Decimal division
            // Explicit casting converts firstValue into double.
            // This allows floating-point division.

            double decimalDivision = (double) firstValue / secondValue;

            System.out.println("Division: " + division);
            System.out.println("Modulus: " + remainder);
            System.out.println("Decimal Division: " + decimalDivision);
        }
        else
        {
            System.out.println("Cannot perform division or modulus by zero.");
        }

        // STEP 12 - Close Scanner
        sc.close();
    }
}