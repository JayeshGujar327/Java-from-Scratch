// use of two constructor no argument and parameterized constructor//

class Task1 {

    String name;
    int age;

    // No-argument constructor
    Task1() {
        this("Jayesh", 24);
    }

    // Parameterized constructor
    Task1(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void main() {

        // Create object with default values
        Task1 t1 = new Task1();

        IO.println(t1.name);
        IO.println(t1.age);
    }
} 
