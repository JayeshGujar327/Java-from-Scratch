// TYPE PROMOTION IN JAVA

// Type promotion is the automatic conversion of numeric
// data types during arithmetic operations.

// Rules of Type Promotion
// 1. byte, short and char are promoted to int in arithmetic.
// 2. If either operand is double, the result is double.
// 3. Otherwise, if either operand is float, the result is float.
// 4. Otherwise, if either operand is long, the result is long.
// 5. Otherwise, the result is int.

public class TypePromotion {

    public static void main(String[] args)
    {
        System.out.println("----- Type Promotion in Java -----");

        // STEP 1 - Byte + Byte = Int

        byte a = 10;
        byte b = 20;

        // Both byte variables are automatically promoted to int.

        int result1 = a + b;

        System.out.println("Byte + Byte = " + result1);


        // STEP 2 - Short + Short = Int

        short c = 100;
        short d = 200;

        // Both short variables are promoted to int.

        int result2 = c + d;

        System.out.println("Short + Short = " + result2);


        // STEP 3 - Char + Int = Int

        char character = 'A';
        int number = 5;

        // Unicode value of A is 65.
        // 65 + 5 = 70

        int result3 = character + number;

        System.out.println("Char + Int = " + result3);


        // STEP 4 - Int + Double = Double

        int quantity = 100;
        double price = 25.50;

        // The int value is automatically converted to double.

        double result4 = quantity + price;

        System.out.println("Int + Double = " + result4);


        // STEP 5 - Multiple Data Type Promotion

        byte num1 = 10;
        int num2 = 20;
        long num3 = 30L;
        float num4 = 40.5f;
        double num5 = 50.5;

        // Step-by-step execution
        // byte + int     = int     (30)
        // int + long     = long    (60)
        // long + float   = float   (100.5)
        // float + double = double  (151.0)

        double result5 = num1 + num2 + num3 + num4 + num5;

        System.out.println("Multiple Data Types = " + result5);


        // STEP 6 - Type Promotion with Explicit Casting

        byte x = 10;
        byte y = 20;

        // byte result6 = x + y;
        // Compilation error because x + y produces an int.

        // Explicit casting converts the int result back to byte.

        byte result6 = (byte) (x + y);

        System.out.println("After Explicit Casting = " + result6);
    }
}
