import java.util.Scanner;
public class ScannerDemo {
    
    public static void main (String[] args)
    {

Scanner sc = new Scanner(System.in);
System.out.println("enter the name : ");
 String name = sc.nextLine();
 System.out.println("enter the age : ");
 int age = sc.nextInt();
 System.out.println("enter the value : ");
 boolean value = sc.nextBoolean();
 
 System.out.println("name:"+name);
  System.out.println("age  :   "+age);
  System.out.println("value :    " + value);

  sc.close();
 



    }
}
