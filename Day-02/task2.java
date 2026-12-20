// use of local,instance and static variable with student registration//

class task2 {
    static int enrollmentNo = 72455719; // static variable
    int rollNo; // instance variable    
    task2(int enrollmentNo, int rollNo) {// parameterized constructor{
        this.rollNo = rollNo;
    }
    void display( String name, int age, String course, String branch ) // local variable //
{
    IO.println("Enrollment No: " + enrollmentNo);
    IO.println("Roll No: " + rollNo);  
    IO.println("Name: " + name);
    IO.println("Age: " + age);  
    IO.println("Course: " + course);
    IO.println("Branch: " + branch);

}
public static void main(String[] args)
{
    task2 t1 = new task2(72455719, 101);
    t1.display("Jayesh", 24, "B.Tech", "CSE");
}
}