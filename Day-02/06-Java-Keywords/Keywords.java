// KEYWORDS IN JAVA

// Keywords are predefined words that have
// special meanings in the Java language.

// public - Access modifier
// class - Declares a class

public class Keywords {

    // static - Belongs to the class
    // final - Prevents reassignment
    static final String COMPANY = "Infosys";

    // int - Integer data type
    int salary;

    // boolean - Boolean data type
    boolean isEmployee = true;

    // Constructor
    Keywords(int salary)
    {
        // this - Refers to the current object
        this.salary = salary;
    }

    // int - Method return type
    int calculateSalary()
    {
        // final - Prevents reassignment
        final int bonus = 5000;

        // return - Returns a result to the caller
        return salary + bonus;
    }

    // void - Method does not return a value
    void display()
    {
        // if - Checks a condition
        if (isEmployee)
        {
            System.out.println("Company: " + COMPANY);
            System.out.println("Salary: " + salary);
            System.out.println("Total: " + calculateSalary());
        }

        // else - Executes when the condition is false
        else
        {
            System.out.println("Employee not found");
        }
    }

    public static void main(String[] args)
    {
        // new - Creates an object
        Keywords obj = new Keywords(25000);

        obj.display();
    }
} 