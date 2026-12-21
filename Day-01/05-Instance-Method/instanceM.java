// instance veriable is associated with the object of class .
//needs to create an object for accessing the instance variable and instance method//


public class instanceM {

    // Static variable
    static String company = "Deloitte";

    // Instance variables
    int diwaliBonus = 10000;
    String employeeName;
    int employeeId;

    // Parameterized constructor //
    instanceM(String ename, int eId)
    {
        employeeName = ename;
        employeeId = eId;
    }

    // Instance method
    void display()
    {
        System.out.println("Company: " + company);
        System.out.println("EmployeeName: " + employeeName);
        System.out.println("EmployeeId: " + employeeId);
        System.out.println("Diwali Bonus: " + diwaliBonus);
        System.out.println("---------------------");
    }

    public static void main(String[] args)
    {
        instanceM obj1 = new instanceM("Jayesh", 101);
        obj1.display();

        instanceM obj2 = new instanceM("Sairaj", 102);
        obj2.display();

        instanceM obj3 = new instanceM("Rushikesh", 103);
        obj3.display();
    }
}