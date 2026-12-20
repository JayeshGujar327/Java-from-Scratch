// Parent class
class task4 {

    int age = 50;

    // Parent constructor
    task4() {
        System.out.println("Parent Constructor");
    }

    // Parent method
    void show() {
        System.out.println("Parent Method");
    }

    // Main method
    public static void main(String[] args) {

        Child c1 = new Child();
        c1.show();
    }
}

// Child class
class Child extends task4 {

    int age = 24;

    // Child constructor
    Child() {
        super(); // Parent constructor
        System.out.println("Child Constructor");
    }

    @Override
    void show() {

        super.show(); // Parent method

        // Parent variable
        System.out.println("Parent Age: " + super.age);

        // Child variable
        System.out.println("Child Age: " + this.age);

        System.out.println("Child Method");
    }
}