class ConstructorOverloading
{

    ConstructorOverloading()
{
 System.out.println("No-argument constructor");
} 
ConstructorOverloading(String name)
{
 System.out.println("Name  " + name);
}
ConstructorOverloading(String name,int age)
{

  System.out.println( "age  " +   age );
}
    ConstructorOverloading(String name, int age, int salary)
    {
       
        System.out.println("Salary: " + salary);
    }



    public static void main(String[] args){
        ConstructorOverloading c1 = new  ConstructorOverloading();
         ConstructorOverloading c2 = new  ConstructorOverloading("jayesh");
          ConstructorOverloading c3 = new  ConstructorOverloading("jayesh",24);
           ConstructorOverloading c4 = new  ConstructorOverloading("jayesh",24, 28000);




    }
}