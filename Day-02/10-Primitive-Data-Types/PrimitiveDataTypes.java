// PRIMITIVE DATA TYPES IN JAVA

// Primitive data types are predefined data types
// used to store simple values directly.

// Java provides eight primitive data types.

// 1. byte
// 2. short
// 3. int
// 4. long
// 5. float
// 6. double
// 7. char
// 8. boolean

public class PrimitiveDataTypes {

    public static void main(String[] args)
    {
        // 1. BYTE
        // Size: 1 byte (8 bits)
        // Range: -128 to 127
        // Used to store small integer values.

        byte age = 22;

        // 2. SHORT
        // Size: 2 bytes (16 bits)
        // Range: -32768 to 32767
        // Used to store relatively small integer values.

        short employeeId = 12345;

        // 3. INT
        // Size: 4 bytes (32 bits)
        // Used to store whole numbers.

        int salary = 50000;

        // 4. LONG
        // Size: 8 bytes (64 bits)
        // Used to store large integer values.
        // L suffix represents a long integer literal.

        long population = 1450000000L;

        // 5. FLOAT
        // Size: 4 bytes (32 bits)
        // Used to store single-precision decimal values.
        // The f suffix represents a float literal.

        float percentage = 85.75f;

        // 6. DOUBLE
        // Size: 8 bytes (64 bits)
        // Used to store double-precision decimal values.

        double accountBalance = 125000.75;

        // 7. CHAR
        // Size: 2 bytes (16 bits)
        // Used to store a single UTF-16 code unit.
        // Character literals use single quotation marks.

        char grade = 'A';

        // 8. BOOLEAN
        // Stores either true or false.
        // Java does not specify a fixed storage size.

        boolean isEmployee = true;

        // Displaying all primitive data types.

        System.out.println("----- Primitive Data Types -----");

        System.out.println("Byte - Age: " + age);

        System.out.println("Short - Employee ID: " + employeeId);

        System.out.println("Int - Salary: " + salary);

        System.out.println("Long - Population: " + population);

        System.out.println("Float - Percentage: " + percentage);

        System.out.println("Double - Account Balance: " + accountBalance);

        System.out.println("Char - Grade: " + grade);

        System.out.println("Boolean - Employee Status: " + isEmployee);
    }
}