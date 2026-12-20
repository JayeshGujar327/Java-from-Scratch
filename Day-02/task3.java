// Create an Employee constructor with parameters matching its fields.//

class employee{
    String name;
    int age;
    String designation;
    employee()
    {
        this("Jayesh", 24, "Software Engineer");    
    }
    employee(String name, int age, String designation){
        this.name = name;
        this.age = age;
        this.designation = designation;
    }
    void display(){
        IO.println("Name: " + name);
        IO.println("Age: " + age);
        IO.println("Designation: " + designation);
    }
    void main(){
        employee e1 = new employee("Jayesh", 24, "Software Engineer");
        e1.display();
    }
}