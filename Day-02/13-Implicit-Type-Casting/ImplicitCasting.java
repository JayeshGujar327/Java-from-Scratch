// IMPLICIT TYPE CASTING IN JAVA

// Implicit type casting is also known as widening conversion.
// Java automatically converts a value from one primitive
// data type to a compatible wider data type.

// No explicit casting operator is required.

// Conversion hierarchy:
// byte -> short -> int -> long -> float -> double
// char -> int -> long -> float -> double

public class ImplicitCasting {

    public static void main(String[] args)
    {
        // Step 1: Initialize byte variable
        byte byteValue = 100;

        // Step 2: byte to short
        short shortValue = byteValue;

        // Step 3: short to int
        int intValue = shortValue;

        // Step 4: int to long
        long longValue = intValue;

        // Step 5: long to float
        // Large integer values may lose precision.
        float floatValue = longValue;

        // Step 6: float to double
        double doubleValue = floatValue;

        // Display all converted values

        System.out.println("----- Implicit Type Casting -----");

        System.out.println("Byte Value: " + byteValue);

        System.out.println("Short Value: " + shortValue);

        System.out.println("Integer Value: " + intValue);

        System.out.println("Long Value: " + longValue);

        System.out.println("Float Value: " + floatValue);

        System.out.println("Double Value: " + doubleValue);

        // CHARACTER TO INTEGER CONVERSION

        // A character stores a UTF-16 code unit.
        char character = 'A';

        // Java automatically converts the character
        // into its corresponding integer value.
        int characterValue = character;

        System.out.println("----- Character Conversion -----");

        System.out.println("Character Value: " + character);

        System.out.println("Integer Value: " + characterValue);
    }
}