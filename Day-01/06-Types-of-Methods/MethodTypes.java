public class MethodTypes {

    // No parameters and no return value
    static void heading()
    {
        System.out.println("Order");
    }

    // With parameters and no return value
    static void showQuantity(int quantity)
    {
        System.out.println("Quantity = " + quantity);
    }

    // No parameters and with return value
    static int price()
    {
        return 230;
    }

    // With parameters and with return value
    static int total(int quantity, int unitPrice)
    {
        return quantity * unitPrice;
    }

    public static void main(String[] args)
    {
        heading();

        showQuantity(3);

        int bill = total(3, price());

        System.out.println("Total = " + bill);
    }
}