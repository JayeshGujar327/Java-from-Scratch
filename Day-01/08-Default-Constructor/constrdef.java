// defualt constructor is an type of constructor which is automatically created 
// by the compiler if there is no constructor defined in the class. 
// It does not take any parameters and initializes the object with default values. //

public class constrdef {
    String name;
int sallary;
int bonus;

    // Default constructor
    constrdef()
    {
        name = "name";
        sallary = 10000;
        bonus = 2000;
    }

    void display (String name, int sallary, int bonus)
    {
        this.name = name;
        this.sallary = sallary;
        this.bonus = bonus;
        System.out.println("Name: "+name);
        System.out.println("Sallary: "+sallary);
        System.out.println("Bonus: "+bonus);
    }

 
 
 public static void main (String args[])
 {
    constrdef obj = new constrdef();
    obj.display("Jayesh", 10000, 2000);
 }
}
