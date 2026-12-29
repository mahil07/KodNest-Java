package pratice;

class Student {
    String name;
    int rollno;
    int age;

    void display() {
        System.out.println("Student details");
        System.out.print(name);
        System.out.println(rollno);
        System.out.println(age);
    }

}

public class q1 {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "raja";
        s1.rollno = 101;
        s1.age = 20;
        s1.display();
    }

}
