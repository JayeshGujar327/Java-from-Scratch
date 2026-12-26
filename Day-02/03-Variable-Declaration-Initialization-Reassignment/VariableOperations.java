public class VariableOperations {

    public static void main(String[] args)
    {
        // 1. Variable Declaration
        // Declaring a variable without assigning a value.
        int salary;

        // 2. Variable Initialization
        // Assigning a value for the first time.
        salary = 20000;

        System.out.println("Initial Salary: " + salary);

        // 3. Variable Reassignment
        // Changing the existing value of a variable.
        salary = 30000;

        System.out.println("Updated Salary: " + salary);

        // 4. Declaration and Initialization together
        int bonus = 5000;

        System.out.println("Bonus: " + bonus);

        // 5. Reassignment using the previous value
        salary = salary + bonus;

        System.out.println("Final Salary: " + salary);

        // 6. Redeclaration
        // Declaring the same local variable again
        // within the same scope causes a compilation error.

        // int salary = 40000;  // Invalid redeclaration
    }
}
