public class MemoryDemo {

    // Static variable
    static String company = "Deloitte";

    // Instance variables
    String name;
    int salary;

    // Parameterized constructor
    MemoryDemo(String name, int salary)
    {
        this.name = name;
        this.salary = salary;
    }

    // Instance method
    void display()
    {
        // Local variable
        int bonus = 5000;

        int total = salary + bonus;

        System.out.println("Company: " + company);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("Bonus: " + bonus);
        System.out.println("Total: " + total);
    }

    public static void main(String[] args)
    {
        MemoryDemo obj = new MemoryDemo("Jayesh", 25000);

        obj.display();
    }
}