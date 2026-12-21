class VariableScope {

    // Static variable
    // Shared among all objects of the class.
    static String company = "Infosys";

    // Instance variable
    // Belongs to an individual object.
    int salary = 23900;

    // No-argument constructor
    VariableScope()
    {
        System.out.println("This is a no-argument constructor");
    }

    // Instance method with parameters
    void display1(int salary, int bonus)
    {
        // Variable shadowing
        // The salary parameter shadows the instance variable.

        // Accessing instance salary using this keyword.
        int total = this.salary + bonus;

        // Accessing static variable
        System.out.println("Company: " + company);

        // Accessing method parameter
        System.out.println("Parameter Salary: " + salary);

        // Accessing instance variable
        System.out.println("Instance Salary: " + this.salary);

        // Accessing bonus parameter
        System.out.println("Bonus: " + bonus);

        // Accessing local variable
        System.out.println("Total Salary: " + total);
    }

    public static void main(String[] args)
    {
        // Object creation
        VariableScope v1 = new VariableScope();

        // Method calling with arguments
        v1.display1(12300, 2390);
    }
}