public class Passbyvalue {

    // Method receives a copy of the original value.
    static void change(int number)
    {
        number = 100;

        System.out.println("Inside method: " + number);
    }

    public static void main(String[] args)
    {
        int a = 50;

        System.out.println("Before method call: " + a);

        change(a);

        System.out.println("After method call: " + a);
    }
}