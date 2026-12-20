class first {
    String name;
    int age;
    static String Company = "ABC Pvt Ltd";

  public  first(String name, int age) {
        this.name = name;
        this.age = age;
        IO.println("this is a constructor");
    }
    void show()
    {
     
        IO.println("Name: " + name + ", Age: " + age);
        IO.println("Name: " + name + ", Age: " + age);
        IO.println(" this is an show method ");
    }
    final void display()
    {
         final int sallary = 10000;
          int bonus = 5000;
          final int total = sallary + bonus;
            IO.println("Sallary: " + sallary + ", Bonus: " + bonus + ", Total: " + total);
          IO.println("this is a final method");
    }
   public static void main(String[] args) {
       first f1 = new first ("jayesh",24);
       first f2 = new first ("sairaj",22);
       f1.show();
       f2.show();
       f1.display();
        f2.display();
      
     
    }
}