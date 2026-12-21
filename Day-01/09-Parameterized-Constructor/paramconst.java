public class paramconst {
    String name;
    int sallary; // instance variable
    int bonus;
paramconst(String name,int sallary,int bonus) // parameterized constructor
{
    this.name=name;
    this.sallary=sallary; // instance variable is initialized with the value of the parameter
    this.bonus=bonus;
}
void display()
{
    System.out.println("Name: "+name);
    System.out.println("Sallary: "+sallary); // instance variable is accessed and printed//
    System.out.println("Bonus: "+bonus);
}
public static void main(String[] args) // main method
{
    paramconst obj=new paramconst("Jayesh",10000,2000);// object is created and parameterized constructor is called//
    obj.display(); // instance method is called to display the values of the instance variables//
    
}
}
