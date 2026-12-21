

// no argument constructor // // no parameter constructor // 

// no argument constructor is a type of constructor that does not take any parameters.
//  It is used to create an object of a class without passing any arguments. 
// The no argument constructor initializes the object with default values or performs some specific actions when the object is created. 
// If no constructor is explicitly defined in a class, the compiler automatically provides a default no argument constructor.
class constructor {
    String name ;
    int age;
    constructor(  ) //no argument constructor //
    
    {
      name = " jayesh"; // local variable is initialized with the value of the instance variable//
      age = 24;
    }
    void show(){
        IO.println("Name: " + name + ", Age: " + age);
    }
   public static void main( String[] arges )
    {
        constructor c1 = new constructor (); // no argument constructor is called when object is created //
        constructor c2 = new constructor ();
        c1.show();
        c2.show();
    }
}