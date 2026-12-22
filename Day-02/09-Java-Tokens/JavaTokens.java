// JAVA TOKENS

// Tokens are the smallest meaningful units of a Java program.

// Five categories of Java tokens:
// 1. Keywords    - public, class, static, void, int, double
// 2. Identifiers - JavaTokens, productName, quantity, price
// 3. Literals    - "Laptop", 101, 2, 45000.0, true
// 4. Operators   - =, +, -, *
// 5. Separators  - ;, (), {}, [], .

public class JavaTokens {

    public static void main(String[] args)
    {
        // String literal
        String productName = "Laptop";

        // Integer literals
        int productId = 101;
        int quantity = 2;

        // Double literals
        double price = 45000.0;
        double discount = 5000.0;

        // Boolean literal
        boolean isAvailable = true;

        // Multiplication operator
        double totalAmount = quantity * price;

        // Subtraction operator
        double finalAmount = totalAmount - discount;

        // Displaying product information
        System.out.println("---------- Product Details ----------");

        System.out.println("Product Name: " + productName);
        System.out.println("Product ID: " + productId);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price: " + price);
        System.out.println("Available: " + isAvailable);

        // Displaying billing information
        System.out.println("---------- Bill Details ----------");

        System.out.println("Total Amount: " + totalAmount);
        System.out.println("Discount: " + discount);
        System.out.println("Final Amount: " + finalAmount);
    }
}