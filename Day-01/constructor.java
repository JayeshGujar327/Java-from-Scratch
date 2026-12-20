class constructor {
    String name ;
    int age;
    constructor( String name , int age )
    
    {
        this.name = name;
        this.age = age;
    }
    void show(){
        IO.println("Name: " + name + ", Age: " + age);
    }
   public static void main( String[] arges )
    {
        constructor c1 = new constructor (" jayesh",24);
        constructor c2 = new constructor (" sairaj",22);
        c1.show();
        c2.show();
    }
}