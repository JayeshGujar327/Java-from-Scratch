
// A static block is a block of code that executes automatically when the JVM initializes a class.//
//Remember
//- A static block executes automatically during class initialization.
//- It executes before main() in these examples.
//- It executes only once per class initialization.
//- It does not require object creation.
//- It can initialize static variables.//

public class Staticblock {

    static int number;

    static
    {
        number = 100;
        System.out.println("Static block executed");
    }

    public static void main(String[] args)
    {
        System.out.println("Number: " + number);
    }
}