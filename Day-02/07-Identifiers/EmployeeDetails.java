class EmployeeDetails {

String employeename;
int employeeid;
double allowance;
String department;
double basicsalary;

final static String COMPANY_NAME = "INFOSYS";
final static int BONUS_AMOUNT = 3400;

EmployeeDetails(String employeename,
int employeeid,
double allowance,
String department,
double basicsalary)
{
this.employeename =  employeename;
this.employeeid = employeeid;
this.department = department;
this.basicsalary = basicsalary;
this.allowance = allowance;
}
void display(){
    
double totalsalary = basicsalary + BONUS_AMOUNT + this.allowance;
System.out.println("employeename: " + employeename);
System.out.println("employid: " + employeeid);
System.out.println("allowance: " + allowance);
System.out.println("department: " + department);
System.out.println("basicsalary: " + basicsalary);
System.out.println("totalsalary: " + totalsalary);
System.out.println("COMPANY_NAME: " + COMPANY_NAME);
System.out.println("BONUS_AMOUNT: " + BONUS_AMOUNT);


}
public static void main(String[] args)

{
    System.out.println(EmployeeDetails.BONUS_AMOUNT);
    System.out.println(EmployeeDetails.COMPANY_NAME);
    

    EmployeeDetails e1 = new EmployeeDetails("jayesh",101,4500.0,"devlopement",45000 );
    e1.display( );
    
}



}


