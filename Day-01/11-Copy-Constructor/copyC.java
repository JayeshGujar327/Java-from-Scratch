class copyC {
    String name;
    int age;
    int sallary;
    copyC (String name, int age, int sallary)
    {
        this.name = name;
        this.age = age;
        this. sallary = sallary;
        System.out.println("this is an parameterized constructor");
    }
    copyC(copyC c1)
    {
this.name = c1.name;
this.age = c1.age;
this.sallary = c1.sallary;

    }
    void display()
    {
          System.out.println("Name: " + name + ", Age: " + age + ", Sallary: " + sallary);
    }
    public static void main (String[] args){
    copyC c1 = new copyC("jayesh",23,50000);
    c1.display();
} }