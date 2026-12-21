
// static is anything related to class rather than object. Static variable and static method can be accessed without creating object of class.
//  Static variable is shared by all objects of class.
//  Static method can only access static variable and static method. 
// Static method cannot access non-static variable and non-static method. 
// Static block is used to initialize static variable.
//  Static block is executed before main method. 
// Static block is executed only once when class is loaded into memory.

class staticM{
    static int quantity = 10; // static variable//
    static int price = 230;
    staticM() {
        System.out.println("Constructor is called"); // constructor//

    }
    static void display() // static method//
    {
          System.out.println("Quantity: " + quantity);
           System.out.println("Price: " + price);
        int total = quantity * price;
        System.out.println("Total: " + total);
    }
    public static void main(String[] args){
        System.out.println(staticM.quantity); // accessing static variable// not creating object//
        System.out.println(staticM.price);
        staticM.display(); // accessing static method// not creating object//
    }
}