package OOP;

public class copy_const{
    public static void main(String[] args) {
        Student s1 =new Student();
        s1.name="Pranav";
        s1.roll=445;
        s1.password="abad";
    }
    
}
class Student{
    String name;
    int roll;
    String password;
}
