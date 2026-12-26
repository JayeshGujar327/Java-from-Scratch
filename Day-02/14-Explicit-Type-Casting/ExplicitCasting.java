// EXPLICIT TYPE CASTING IN JAVA

// Explicit type casting is also known as narrowing type casting.
// It is used to manually convert a value from one data type
// to another when Java requires an explicit conversion.
 
// Syntax
// targetDataType variable = (targetDataType) value;

// Narrowing conversion sequence
// double -> float -> long -> int -> short -> byte

// Explicit casting may cause data loss or overflow.

public class ExplicitCasting {

    public static void main(String[] args)
    {
        // STEP 1 - Declare and initialize a double variable

        double price = 100.75;

        // STEP 2 - Convert double into float

        float floatValue = (float) price;

        // STEP 3 - Convert float into long
        // Decimal part is removed.

        long longValue = (long) floatValue;

        // STEP 4 - Convert long into int

        int intValue = (int) longValue;

        // STEP 5 - Convert int into short

        short shortValue = (short) intValue;

        // STEP 6 - Convert short into byte

        byte byteValue = (byte) shortValue;

        // STEP 7 - Display all converted values

        System.out.println("----- Explicit Type Casting -----");

        System.out.println("Double: " + price);
        System.out.println("Float: " + floatValue);
        System.out.println("Long: " + longValue);
        System.out.println("Int: " + intValue);
        System.out.println("Short: " + shortValue);
        System.out.println("Byte: " + byteValue);

        // STEP 8 - Integer to character conversion

        System.out.println("\n----- Integer to Character -----");

        int a = 65;
        int b = 66;
        int c = 90;
        int d = 97;

        System.out.println("65 = " + (char) a);
        System.out.println("66 = " + (char) b);
        System.out.println("90 = " + (char) c);
        System.out.println("97 = " + (char) d);

        // STEP 9 - Demonstrate data loss

        System.out.println("\n----- Data Loss -----");

        double salary = 25000.99;
        int convertedSalary = (int) salary;

        System.out.println("Original Salary: " + salary);
        System.out.println("Converted Salary: " + convertedSalary);

        // STEP 10 - Demonstrate overflow

        // Byte range is -128 to 127.
        // 130 exceeds the maximum byte value.
        // Narrowing keeps only the lowest 8 bits.

        System.out.println("\n----- Overflow -----");

        int number = 130;
        byte result = (byte) number;

        System.out.println("Original Number: " + number);
        System.out.println("Converted Number: " + result);
    }
}
