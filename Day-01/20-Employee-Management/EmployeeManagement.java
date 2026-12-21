public class EmployeeManagement {

    // Static variables
    static String company = "Deloitte";
    static int count = 0;

    // Instance variables
    String name;
    int employeeId;
    int salary;

    // Final variable
    final int bonus = 5000;

    // Static block
    static
    {
        System.out.println("Employee Management System");
        System.out.println("Company: " + company);
        System.out.println("-------------------------");
    }

    // No-argument constructor and constructor chaining
    EmployeeManagement()
    {
        this("Unknown", 0, 0);
    }

    // Parameterized constructor
    EmployeeManagement(String name, int employeeId, int salary)
    {
        this.name = name;
        this.employeeId = employeeId;
        this.salary = salary;

        count++;
    }

    // Copy constructor
    EmployeeManagement(EmployeeManagement obj)
    {
        this(obj.name, obj.employeeId, obj.salary);
    }

    // Static method
    static void companyDetails()
    {
        System.out.println("Company: " + company);
    }

    // Instance method with return value
    int calculateSalary()
    {
        int total = salary + bonus;

        return total;
    }

    // Pass-by-value
    static void increment(int salary)
    {
        salary = salary + 2000;

        System.out.println("Temporary salary: " + salary);
    }

    // Final instance method
    final void display()
    {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Salary: " + salary);
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + calculateSalary());

        System.out.println("-------------------------");
    }

    // Main method
    public static void main(String[] args)
    {
        // No-argument constructor
        EmployeeManagement e1 = new EmployeeManagement();

        // Parameterized constructor
        EmployeeManagement e2 =
            new EmployeeManagement("Jayesh", 101, 25000);

        // Copy constructor
        EmployeeManagement e3 =
            new EmployeeManagement(e2);

        // Changing copied object details
        e3.name = "Sairaj";
        e3.employeeId = 102;

        // Instance method calling
        e1.display();
        e2.display();
        e3.display();

        // Static method calling
        companyDetails();

        // Pass-by-value
        increment(e2.salary);

        System.out.println("Original salary: " + e2.salary);

        // Autoboxing
        Integer salaryObject = e2.salary;

        // Unboxing
        int originalSalary = salaryObject;

        System.out.println("Autoboxing: " + salaryObject);
        System.out.println("Unboxing: " + originalSalary);

        // Command-line arguments
        if (args.length > 0)
        {
            System.out.println("Admin: " + args[0]);
        }

        // Total object count
        System.out.println("Total Employees: " + count);
    }
}