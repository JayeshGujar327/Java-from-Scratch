import java.util.Scanner;
public class EmployeeScanner {
    
    public static void main (String[] args)
    {

Scanner sc = new Scanner(System.in);



System.out.println("enter employeename : ");
 String employeename = sc.nextLine();


 System.out.println("enter the employeeId : ");
 int employeeId = sc.nextInt();


System.out.println("enter employee  basicsalary : ");

 double basicsalary = sc.nextDouble();
 
 System.out.println("name : " + employeename);
  System.out.println("ID :   " +employeeId );
  System.out.println("salary : " + basicsalary);

  sc.close();
 



    }
}
