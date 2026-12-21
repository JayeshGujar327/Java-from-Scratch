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
         new  ConstructorOverloading();
         new  ConstructorOverloading("jayesh");
         new  ConstructorOverloading("jayesh",24);
            new  ConstructorOverloading("jayesh",24, 28000);




    }
}