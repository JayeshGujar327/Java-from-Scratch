// object creation is the process of creating an instance of a class in Java. An object is an instance of a class that has its own state and behavior. In Java, objects are created using the new keyword followed by the constructor of the class.

class student {  // class definition//
    String name;
    int age;

   

    // Method to display student details
    void display(String name, int age) { // method definition// // parameterized method//
        this.name = name; // instance variable is initialized with the value of the parameter//
        this.age = age; // instance variable is initialized with the value of the parameter//
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
    public static void main(String[] args) {
        // Creating an object of the student class
        student s1 = new student();
        s1.display("Jayesh", 20);

        student s2 = new student();
        s2.display("Sairaj", 21);
    }
}

