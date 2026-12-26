import java.util.Scanner;

// RELATIONAL OPERATORS IN JAVA

// Relational operators are used to compare two values.
// They return a boolean result, either true or false.

// ==  Equal to 
// !=  Not equal to
// >   Greater than
// <   Less than
// >=  Greater than or equal to
// <=  Less than or equal to

public class RelationalOperators {

    public static void main(String[] args)
    {
        // STEP 1 - Create a Scanner object
        Scanner sc = new Scanner(System.in);

        // STEP 2 - Accept the first number
        System.out.print("Enter the first number: ");
        int firstNumber = sc.nextInt();

        // STEP 3 - Accept the second number
        System.out.print("Enter the second number: ");
        int secondNumber = sc.nextInt();

        // STEP 4 - Check whether both numbers are equal
        boolean isEqual = firstNumber == secondNumber;

        // STEP 5 - Check whether both numbers are different
        boolean isNotEqual = firstNumber != secondNumber;

        // STEP 6 - Check whether first number is greater
        boolean isGreater = firstNumber > secondNumber;

        // STEP 7 - Check whether first number is smaller
        boolean isSmaller = firstNumber < secondNumber;

        // STEP 8 - Check greater than or equal to
        boolean isGreaterOrEqual = firstNumber >= secondNumber;

        // STEP 9 - Check less than or equal to
        boolean isSmallerOrEqual = firstNumber <= secondNumber;

        // STEP 10 - Display all comparison results
        System.out.println("\n----- Relational Operators -----");

        System.out.println("Equal to: " + isEqual);
        System.out.println("Not equal to: " + isNotEqual);
        System.out.println("Greater than: " + isGreater);
        System.out.println("Less than: " + isSmaller);
        System.out.println("Greater than or equal to: " + isGreaterOrEqual);
        System.out.println("Less than or equal to: " + isSmallerOrEqual);

        // STEP 11 - Close the Scanner
        sc.close();
    }
}
