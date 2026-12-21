public class wrapper {

    public static void main(String[] args)
    {
        // Primitive data type
        int number = 100;

        // Autoboxing
        // Automatically converts primitive int into Integer object.
        Integer obj = number;

        // Unboxing
        // Automatically converts Integer object into primitive int.
        int value = obj;

        System.out.println("Original value: " + number);
        System.out.println("Autoboxing: " + obj);
        System.out.println("Unboxing: " + value);
    }
}