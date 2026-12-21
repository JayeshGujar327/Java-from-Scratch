public class callbyreference{

    // Instance variable
    int number = 50;

    // Receives a copy of the object reference
    static void change(callbyreference obj)
    {
        obj.number = 100;

        System.out.println("Inside method: " + obj.number);
    }

    public static void main(String[] args)
    {
        // Object creation
        callbyreference r1 = new callbyreference();

        System.out.println("Before method call: " + r1.number);

        change(r1);

        System.out.println("After method call: " + r1.number);
    }
}