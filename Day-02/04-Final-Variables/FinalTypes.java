public class FinalTypes {

    // Static final variable
    // Shared among all objects.
    static final String COMPANY = "Deloitte";

    // Blank final instance variable
    final int employeeId;

    // Parameterized constructor
    FinalTypes(int employeeId)
    { 
        this.employeeId = employeeId;
    }

    // Final parameter
    void display(final int salary)
    {
        // Final local variable
        final int bonus = 5000;

        int total = salary + bonus;

        System.out.println("Company: " + COMPANY);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Salary: " + salary);
        System.out.println("Bonus: " + bonus);
        System.out.println("Total: " + total);

        System.out.println("------------------");
    }

    public static void main(String[] args)
    {
        FinalTypes e1 = new FinalTypes(101);
        FinalTypes e2 = new FinalTypes(102);

        e1.display(25000);
        e2.display(30000);
    }
}
